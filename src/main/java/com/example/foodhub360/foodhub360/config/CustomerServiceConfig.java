@Configuration
public class CustomerServiceConfig {
    
    @Value("${order.service.url:http://localhost:8083}")
    private String orderServiceUrl;
    
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}