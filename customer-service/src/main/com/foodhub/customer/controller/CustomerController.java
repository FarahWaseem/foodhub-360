package controller;
import java.util.List;
import main.java.com.example.foodhub360.foodhub360.dto.CustomerCreateRequest;
import main.java.com.example.foodhub360.foodhub360.dto.CustomerResponse;
import main.java.com.example.foodhub360.foodhub360.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins ="*")
public class CustomerController {
    private final CustomerService customerService; 
    public CustomerController(CustomerService customerService) { 
        this.customerService = customerService; 
    } 
    @PostMapping 
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerCreateRequest request) { 
            CustomerResponse response = customerService.createCustomer(request); 
            return ResponseEntity.status(HttpStatus.CREATED).body(response); 
        } 
    @GetMapping("/{customerId}") 
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String customerId) { 
        CustomerResponse response = customerService.getCustomer(customerId); 
        return ResponseEntity.ok(response); 
    } 
    @PutMapping("/{customerId}/loyalty") 
    public ResponseEntity<CustomerResponse> updateLoyaltyPoints( 
            @PathVariable String customerId, 
            @RequestParam Integer points) { 
        CustomerResponse response = customerService.updateLoyaltyPoints(customerId, points); 
        return ResponseEntity.ok(response); 
    } 
    @GetMapping 
    public ResponseEntity<List<CustomerResponse>> getAllCustomers() { 
        List<CustomerResponse> customers = customerService.getAllCustomers(); 
        return ResponseEntity.ok(customers); 
    }
}
