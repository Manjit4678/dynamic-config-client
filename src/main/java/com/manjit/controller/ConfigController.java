package com.manjit.controller;

import com.manjit.client.config.DynamicConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ConfigController {

    private final DynamicConfig dynamicConfig;

    @GetMapping("/config")
    public Map<String, Object> getConfig() {

        return Map.of(
                "message", dynamicConfig.getMessage(),
                "apiTimeout", dynamicConfig.getApiTimeout(),
                "retryCount", dynamicConfig.getRetryCount()
        );
    }
}