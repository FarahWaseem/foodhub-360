package com.foodhub.customer.graphql;

import com.foodhub.customer.dto.CustomerCreateRequest;
import com.foodhub.customer.dto.CustomerResponse;
import com.foodhub.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CustomerGraphQLResolver {

    private final CustomerService customerService;

    @QueryMapping
    @PreAuthorize("hasRole('ADMIN') or authentication.name == #customerId")
    public CustomerResponse customer(@Argument String customerId) {
        return customerService.getCustomer(customerId);
    }

    @QueryMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<CustomerResponse> customers() {
        return customerService.getAllCustomers();
    }

    // Customers register through POST /api/customers
    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CustomerResponse createCustomer(@Argument CreateCustomerInput input) {
        CustomerCreateRequest request = new CustomerCreateRequest();
        request.setName(input.getName());
        request.setEmail(input.getEmail());
        request.setPhone(input.getPhone());
        request.setPassword(input.getPassword());

        return customerService.createCustomer(request);
    }
}
