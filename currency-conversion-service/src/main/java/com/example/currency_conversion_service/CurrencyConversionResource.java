package com.example.currency_conversion_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.HashMap;

@RestController
public class CurrencyConversionResource {

    private final String EXCHANGE_URL = "http://localhost:8000/currency-exchange/from/{from}/to/{to}";

    private final RestClient restClient;

    private final CurrencyExchangeProxy currencyExchangeProxy;

    public CurrencyConversionResource(RestClient restClient, CurrencyExchangeProxy currencyExchangeProxy) {
        this.restClient = restClient;
        this.currencyExchangeProxy = currencyExchangeProxy;
    }

    @GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{qty}")
    public ResponseEntity<CurrencyConversion> getRetrieveValueRestClient(@PathVariable String from, @PathVariable String to, @PathVariable double qty) {

        HashMap<String, String> pathVariables = new HashMap<>();
        pathVariables.put("from", from);
        pathVariables.put("to", to);

        CurrencyConversion response = restClient.get().uri(EXCHANGE_URL, pathVariables).retrieve().body(CurrencyConversion.class);

        return ResponseEntity.ok(new CurrencyConversion(response.id(), from, to, response.conversionMultiple(), qty, response.conversionMultiple() * qty, response.environment()));
    }

    @GetMapping("/currency-conversion-feign/from/{from}/to/{to}/quantity/{qty}")
    public ResponseEntity<CurrencyConversion> getRetrieveValueFeignClient(@PathVariable String from, @PathVariable String to, @PathVariable double qty) {
        CurrencyConversion response = currencyExchangeProxy.retrieveExchangeValue(from, to).getBody();

        return ResponseEntity.ok(new CurrencyConversion(response.id(), from, to, response.conversionMultiple(), qty, response.conversionMultiple() * qty, response.environment()));
    }

}
