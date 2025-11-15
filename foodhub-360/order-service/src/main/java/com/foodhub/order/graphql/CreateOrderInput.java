package com.foodhub.order.graphql;

import com.foodhub.order.dto.DeliveryAddressRequest;
import com.foodhub.order.dto.OrderItemRequest;
import com.foodhub.order.enums.PaymentMethod;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderInput {
    private String customerId;
    private String restaurantId;
    private String branchId;
    private List<OrderItemRequest> items;
    private DeliveryAddressRequest deliveryAddress;
    private PaymentMethod paymentMethod;
    private String notes;
}

