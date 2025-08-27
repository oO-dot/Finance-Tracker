package com.example.financetracker.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

// Этот класс представляет данные об одной валюте. Когда API ЦБ возвращает информацию о курсах, каждая валюта описывается этими полями. Можем открыть по ссылке https://www.cbr-xml-daily.ru/d  aily_json.js
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Currency {

    @JsonProperty("ID") // указывает, что поле id в Java должно называться полем ID в JSON
    String id; // Уникальный идентификатор валюты в системе ЦБ

    @JsonProperty("NumCode")
    String numCode; // Цифровой код валюты (международный стандарт)

    @JsonProperty("CharCode")
    String charCode; // Символьный код валюты (например, USD, EUR)

    @JsonProperty("Nominal")
    int nominal; // Номинал (например, 1 доллар или 10 йен)

    @JsonProperty("Name")
    String name; // Название валюты на русском языке

    @JsonProperty("Value")
    double value; // Курс валюты к рублю

    @JsonProperty("Previous")
    double previous; // Предыдущее значение курса

}
