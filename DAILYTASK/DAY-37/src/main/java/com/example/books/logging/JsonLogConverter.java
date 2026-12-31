package com.example.books.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.pattern.CompositeConverter;
import com.example.books.service.EmailMasker;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Emits one JSON object per log event. Message text is email-masked before
 * serialization, and correlationId is copied from the request MDC.
 */
public class JsonLogConverter extends CompositeConverter<ILoggingEvent> {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Override
    protected String transform(ILoggingEvent event, String message) {
        Map<String, Object> json = new LinkedHashMap<>();
        json.put("timestamp", Instant.ofEpochMilli(event.getTimeStamp()).toString());
        json.put("level", event.getLevel().toString());
        json.put("logger", event.getLoggerName());
        json.put("thread", event.getThreadName());
        json.put("correlationId", event.getMDCPropertyMap().getOrDefault("correlationId", "N/A"));
        json.put("message", EmailMasker.mask(message));
        if (event.getThrowableProxy() != null) {
            json.put("exception", event.getThrowableProxy().getClassName());
        }
        try {
            return MAPPER.writeValueAsString(json);
        } catch (JsonProcessingException ex) {
            return "{\"level\":\"ERROR\",\"message\":\"Unable to serialize log event\"}";
        }
    }
}
