package com.manjit.client.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Getter
@Component
@RefreshScope
public class DynamicConfig {

    @Value("${app.message}")
    private String message;

    @Value("${server-config.api-timeout-ms}")
    private Integer apiTimeout;

    @Value("${server-config.retry-count}")
    private Integer retryCount;
}