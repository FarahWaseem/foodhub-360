package com.foodhub.order.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class FeignClientInterceptor implements RequestInterceptor {

    private static final String AUTHORIZATION_HEADER = "Authorization";

    @Override
    public void apply(RequestTemplate requestTemplate) {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                if (request != null) {
                    String authorizationHeader = request.getHeader(AUTHORIZATION_HEADER);
                    
                    if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                        requestTemplate.header(AUTHORIZATION_HEADER, authorizationHeader);
                    }
                }
            }
        } catch (Exception e) {
            // Log but don't fail the request
            System.err.println("Failed to get authorization header from request context: " + e.getMessage());
        }
    }
}

