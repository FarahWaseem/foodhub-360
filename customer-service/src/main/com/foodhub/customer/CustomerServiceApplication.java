@SpringBootApplication 
@EnableEurekaClient
@EnableJpaRepositories
public class CustomerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    @Bean
    public PasswordEncoder passwordEncoder() { 
         return new BCryptPasswordEncoder();
    }
    @Bean 
    public RestTemplate restTemplate() {
         return new RestTemplate(); 
    }
}