package main.java.com.foodhub.order;

@SpringBootApplication
@EnableEurekaClient
@EnableMongoRepositories
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
    
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    
}
