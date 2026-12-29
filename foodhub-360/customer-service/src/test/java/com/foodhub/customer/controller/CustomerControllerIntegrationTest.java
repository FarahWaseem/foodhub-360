package com.foodhub.customer.controller;

import com.foodhub.customer.dto.AuthRequest;
import com.foodhub.customer.dto.AuthResponse;
import com.foodhub.customer.dto.CustomerCreateRequest;
import com.foodhub.customer.dto.CustomerResponse;
import com.foodhub.customer.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Testcontainers
class CustomerControllerIntegrationTest {

    private static final String PASSWORD = "Password123!";

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private CustomerRepository customerRepository;

    @BeforeEach
    void setUp() {
        customerRepository.deleteAll();
    }

    @Test
    void createCustomer_savesTheCustomer() {
        ResponseEntity<CustomerResponse> response = register("ahmad@example.com");

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertTrue(customerRepository.existsByEmail("ahmad@example.com"));
    }

    @Test
    void createCustomer_rejectsAUsedEmail() {
        register("ahmad@example.com");

        assertEquals(HttpStatus.CONFLICT, restTemplate
                .postForEntity("/api/customers", request("ahmad@example.com"), String.class).getStatusCode());
    }

    @Test
    void getCustomer_returnsTheSignedInCustomer() {
        String id = register("ahmad@example.com").getBody().getCustomerId();

        ResponseEntity<CustomerResponse> response = getCustomer(id, signIn("ahmad@example.com"), CustomerResponse.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("ahmad@example.com", response.getBody().getEmail());
    }

    @Test
    void getCustomer_hidesOtherCustomers() {
        register("ahmad@example.com");
        String otherId = register("sara@example.com").getBody().getCustomerId();

        assertEquals(HttpStatus.FORBIDDEN,
                getCustomer(otherId, signIn("ahmad@example.com"), String.class).getStatusCode());
    }

    private CustomerCreateRequest request(String email) {
        CustomerCreateRequest request = new CustomerCreateRequest();
        request.setName("Ahmad Mohammed");
        request.setEmail(email);
        request.setPhone("+972599123456");
        request.setPassword(PASSWORD);
        return request;
    }

    private ResponseEntity<CustomerResponse> register(String email) {
        return restTemplate.postForEntity("/api/customers", request(email), CustomerResponse.class);
    }

    private String signIn(String email) {
        AuthRequest request = new AuthRequest();
        request.setEmail(email);
        request.setPassword(PASSWORD);
        return restTemplate.postForObject("/api/auth/login", request, AuthResponse.class).getToken();
    }

    private <T> ResponseEntity<T> getCustomer(String id, String token, Class<T> type) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return restTemplate.exchange("/api/customers/" + id, HttpMethod.GET, new HttpEntity<>(headers), type);
    }
}
