package com.foodhub.customer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerServiceConfig {

    @Value("${order.service.url:http://localhost:8083}")
    private String orderServiceUrl;
}