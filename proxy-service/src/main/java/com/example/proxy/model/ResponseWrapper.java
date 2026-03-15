package com.example.proxy.model;

import java.time.LocalDateTime;

/**
 * Универсальная обёртка для ответов с метаданными
 */
public class ResponseWrapper<T> {

    private T payload;
    private boolean success;
    private String source;
    private String message;
    private LocalDateTime timestamp;

    public ResponseWrapper() {
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Создать успешный ответ
     */
    public static <T> ResponseWrapper<T> success(T payload, String source) {
        ResponseWrapper<T> wrapper = new ResponseWrapper<>();
        wrapper.payload = payload;
        wrapper.success = true;
        wrapper.source = source;
        wrapper.message = "Success";
        return wrapper;
    }

    /**
     * Создать ответ с ошибкой
     */
    public static <T> ResponseWrapper<T> error(String message, String source) {
        ResponseWrapper<T> wrapper = new ResponseWrapper<>();
        wrapper.payload = null;
        wrapper.success = false;
        wrapper.source = source;
        wrapper.message = message;
        return wrapper;
    }

    // Getters (сеттеры не нужны - все устанавливается через фабричные методы)
    public T getPayload() {
        return payload;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getSource() {
        return source;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "ResponseWrapper{" +
                "success=" + success +
                ", source='" + source + '\'' +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
