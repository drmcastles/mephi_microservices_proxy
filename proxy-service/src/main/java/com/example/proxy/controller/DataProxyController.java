package com.example.proxy.controller;

import com.example.proxy.model.ResponseWrapper;
import com.example.proxy.service.ProxyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Контроллер для обработки запросов к прокси
 */
@RestController
@RequestMapping("/api")
public class DataProxyController {

    @Autowired
    private ProxyService proxyService;

    /**
     * Синхронный запрос к провайдеру
     *
     * Пример запроса:
     * POST /api/data/sync?providerUrl=http://provider-1:8080
     *
     * @param providerUrl URL провайдера (обязательный параметр)
     * @return Обёрнутый ответ с метаданными
     */
    @PostMapping("/data/sync")
    public ResponseEntity<ResponseWrapper<Double>> fetchDataSync(
            @RequestParam String providerUrl) {

        if (providerUrl == null || providerUrl.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(ResponseWrapper.error("providerUrl parameter is required", "CLIENT"));
        }

        ResponseWrapper<Double> result = proxyService.fetchDataSync(providerUrl);
        return ResponseEntity.ok(result);
    }

    /**
     * Статус прокси сервиса
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("service", "proxy-service");
        status.put("timestamp", java.time.LocalDateTime.now());
        status.put("features", new String[] {"sync_routing", "error_handling", "response_wrapper"});
        return ResponseEntity.ok(status);
    }
}
