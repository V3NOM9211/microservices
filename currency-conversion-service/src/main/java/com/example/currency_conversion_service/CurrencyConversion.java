package com.example.currency_conversion_service;

public record CurrencyConversion(int id, String from, String to, double conversionMultiple, Double quantity,
                                 Double totalCalculatedAmount, String environment) {
}