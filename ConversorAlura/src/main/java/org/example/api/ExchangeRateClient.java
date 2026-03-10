package org.example.api;

import com.google.gson.Gson;
import org.example.model.ExchangeResponse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateClient {

    private static final String API_KEY = "6d89922b3eb220d298f7a649";
    private static final String URL =
            "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/USD";

    public ExchangeResponse getRates() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), ExchangeResponse.class);

        } catch (Exception e) {
            throw new RuntimeException("Error al consumir la API");
        }
    }
}