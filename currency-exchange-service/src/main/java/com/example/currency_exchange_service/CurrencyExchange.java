package com.example.currency_exchange_service;

public record CurrencyExchange(
        int id,
        String from,
        String to,
        double conversionMultiple,
        String environment
) {
}