package org.example.service;

import org.example.api.ExchangeRateClient;
import org.example.model.ExchangeResponse;

public class CurrencyConverterService {

    private final ExchangeRateClient client = new ExchangeRateClient();

    public double convert(String from, String to, double amount) {

        ExchangeResponse response = client.getRates();

        double rateFrom = response.getConversion_rates().get(from);
        double rateTo = response.getConversion_rates().get(to);

        double amountInUSD = amount / rateFrom;
        return amountInUSD * rateTo;
    }
}
