package com.example.currency_exchange_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class CurrencyExchangeResource {

    @Autowired
    private Environment env;

    @Autowired
    private CurrencyExchangeRepository repository;

    @GetMapping("/currency-exchange/from/{from}/to/{to}")
    public ResponseEntity<CurrencyExchange> retrieveExchangeValue(@PathVariable String from, @PathVariable String to) {
        Optional<CurrencyExchange> exchangeOpt = repository.findByFromAndTo(from, to);

        if (exchangeOpt.isEmpty()) throw new RuntimeException("Unable to find for " + from + " and " + to);
        CurrencyExchange exchange = exchangeOpt.get();
        exchange.setEnvironment(env.getProperty("local.server.port"));

        return ResponseEntity.ok(exchange);
    }


}
