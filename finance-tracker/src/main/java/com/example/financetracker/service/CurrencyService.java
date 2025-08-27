package com.example.financetracker.service;

import com.example.financetracker.dto.api.CbrDailyResponse;
import com.example.financetracker.dto.api.Currency;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Mono<Map<String, Currency>> getDailyCurrencies() {
        log.info("Fetching daily currencies from CBR API");

        return webClient.get()
                .uri("/daily_json.js")
                .retrieve()
                .bodyToMono(String.class) // Получаем ответ как строку
                .map(this::parseJsonResponse) // Парсим вручную
                .doOnSuccess(response -> log.info("Successfully fetched currencies"))
                .doOnError(error -> log.error("Error fetching currencies: {}", error.getMessage()));
    }

    private Map<String, Currency> parseJsonResponse(String json) {
        try {
            CbrDailyResponse response = objectMapper.readValue(json, CbrDailyResponse.class);
            return response.getValute();
        } catch (Exception e) {
            log.error("Failed to parse JSON response: {}", json, e);
            throw new RuntimeException("Failed to parse JSON response from CBR API", e);
        }
    }

    public Mono<BigDecimal> convertToRub(String currencyCode, BigDecimal amount) {
        if ("RUB".equalsIgnoreCase(currencyCode)) {
            return Mono.just(amount);
        }

        return getDailyCurrencies()
                .map(valute -> {
                    Currency currency = valute.get(currencyCode);
                    if (currency == null) {
                        throw new RuntimeException("Currency not found: " + currencyCode);
                    }
                    double converted = amount.doubleValue() * (currency.getValue() / currency.getNominal());
                    return BigDecimal.valueOf(converted);
                });
    }
}