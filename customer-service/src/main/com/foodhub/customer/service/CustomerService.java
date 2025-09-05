package main.java.com.example.foodhub360.foodhub360.service;

import main.java.com.example.foodhub360.foodhub360.Customer;
import main.java.com.example.foodhub360.foodhub360.dto.CustomerCreateRequest;
import main.java.com.example.foodhub360.foodhub360.dto.CustomerResponse;
import main.java.com.example.foodhub360.foodhub360.exception.EmailAlreadyExistsException;
import main.java.com.example.foodhub360.foodhub360.repository.CustomerRepository;

@Service
@Trnsactional
public class CustomerService {
    private final CustomerRepository customerRepository; 
    private final PasswordEncoder passwordEncoder; 
    public CustomerService(CustomerRepository customerRepository, PasswordEncoder passwordEncoder) { 
        this.customerRepository = customerRepository; 
        this.passwordEncoder = passwordEncoder; 
    } 
    public CustomerResponse createCustomer(CustomerCreateRequest request) { 
        if (customerRepository.existsByEmail(request.getEmail())) { 
            throw new EmailAlreadyExistsException("Email already exists: " + request.getEmail()); 
        } 
        Customer customer = new Customer( request.getName(), request.getEmail(), request.getPhone(), passwordEncoder.encode(request.getPassword()) ); 
        // Add addresses 
        for (AddressRequest addressRequest : request.getAddresses()) { 
            CustomerAddress address = new CustomerAddress( customer, addressRequest.getType(), addressRequest.getStreet(), addressRequest.getCity() ); 
            address.setPostalCode(addressRequest.getPostalCode()); 
            customer.getAddresses().add(address); 
        } 
        Customer savedCustomer = customerRepository.save(customer); 
        return new CustomerResponse(savedCustomer); 
    } 
    public CustomerResponse getCustomer(String customerId) { 
        Customer customer = customerRepository.findById(customerId) 
        .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId)); 
        return new CustomerResponse(customer); 
    } 
    public CustomerResponse updateLoyaltyPoints(String customerId, Integer points) { 
        Customer customer = customerRepository.findById(customerId) 
        .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId)); 
        customer.setLoyaltyPoints(customer.getLoyaltyPoints() + points); 
        // Update membership level based on points 
        updateMembershipLevel(customer); 
        Customer savedCustomer = customerRepository.save(customer); 
        return new CustomerResponse(savedCustomer); 
    } 
    private void updateMembershipLevel(Customer customer) { 
        Integer points = customer.getLoyaltyPoints(); 
        if (points >= 1000) { 
            customer.setMembershipLevel(MembershipLevel.PLATINUM); 
        } 
        else if (points >= 500) { 
            customer.setMembershipLevel(MembershipLevel.GOLD); 
        } 
        else if (points >= 100) { 
            customer.setMembershipLevel(MembershipLevel.SILVER); 
        } 
    } 
    public List<CustomerResponse> getAllCustomers() { 
        return customerRepository.findAll().stream() 
        .map(CustomerResponse::new) 
        .collect(Collectors.toList()); 
    }
}
