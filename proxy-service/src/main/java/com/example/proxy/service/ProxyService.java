package com.example.proxy.service;

import com.example.proxy.model.ResponseWrapper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

/**
 * Сервис для маршрутизации запросов к провайдерам данных
 */
@Service
public class ProxyService {

    private final WebClient webClient;

    public ProxyService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    /**
     * Синхронный запрос к провайдеру данных
     * @param providerUrl URL провайдера (например: "http://provider-1:8080")
     * @return Обёрнутый ответ с метаданными
     */
    public ResponseWrapper<Double> fetchDataSync(String providerUrl) {
        System.out.println("[PROXY] Requesting data from: " + providerUrl);

        try {
            // Выполняем синхронный запрос с таймаутом 5 секунд
            Double value = webClient.get()
                    .uri(providerUrl + "/api/data")
                    .retrieve()
                    .bodyToMono(Double.class)
                    .block();  // Блокирующий вызов для синхронного режима

            System.out.println("[PROXY] ✓ Success from " + providerUrl + ": " + value);
            return ResponseWrapper.success(value, providerUrl);

        } catch (WebClientResponseException e) {
            String errorMessage = "Provider returned error " + e.getRawStatusCode() + ": " + e.getStatusText();
            System.err.println("[PROXY] ✗ Error from " + providerUrl + ": " + errorMessage);
            return ResponseWrapper.error(errorMessage, providerUrl);

        } catch (Exception e) {
            String errorMessage = "Connection failed: " + e.getMessage();
            System.err.println("[PROXY] ✗ Connection error to " + providerUrl + ": " + errorMessage);
            return ResponseWrapper.error(errorMessage, providerUrl);
        }
    }
}
