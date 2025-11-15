package com.foodhub.order.graphql;

import com.foodhub.order.dto.CustomerDto;
import com.foodhub.order.dto.OrderResponse;
import com.foodhub.order.grpc.CustomerGrpcClient;
import graphql.kickstart.tools.GraphQLResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// Field resolver to get customer data for orders
@Component
public class OrderFieldResolver implements GraphQLResolver<OrderResponse> {

    @Autowired
    private CustomerGrpcClient customerGrpcClient;

    public CustomerDto customer(OrderResponse order) {
        return customerGrpcClient.getCustomer(order.getCustomerId());
    }
}

