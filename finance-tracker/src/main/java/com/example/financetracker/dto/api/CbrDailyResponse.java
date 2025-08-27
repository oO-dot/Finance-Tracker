package com.example.financetracker.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.Map;

// Этот класс представляет структуру JSON-ответа от API ЦБ
// Этот класс представляет полный ответ от API ЦБ. Он содержит не только курсы валют, но и метаданные (дату, время и т.д.).
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CbrDailyResponse {

    @JsonProperty("Date")
    String date; // Дата актуальности курсов

    @JsonProperty("PreviousDate")
    String previousDate; // Предыдущая дата обновления

    @JsonProperty("PreviousURL")
    String previousURL; // Ссылка на предыдущие курсы

    @JsonProperty("Timestamp")
    String timestamp; // Временная метка

    @JsonProperty("Valute")
    Map<String, Currency> valute; // Словарь валют, где ключ - код валюты (USD, EUR)

}
