package com.foodhub.order.graphql;

import com.foodhub.order.dto.CustomerDto;
import com.foodhub.order.dto.OrderResponse;
import com.foodhub.order.grpc.CustomerGrpcClient;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

/** Loads the customer of an order over gRPC, only when the query asks for it. */
@Controller
@RequiredArgsConstructor
public class OrderFieldResolver {

    private final CustomerGrpcClient customerGrpcClient;

    @SchemaMapping(typeName = "Order", field = "customer")
    public CustomerDto customer(OrderResponse order) {
        return customerGrpcClient.getCustomer(order.getCustomerId());
    }
}
