package com.foodhub.order.graphql;

import com.foodhub.order.dto.CreateOrderRequest;
import com.foodhub.order.dto.OrderResponse;
import com.foodhub.order.enums.OrderStatus;
import com.foodhub.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

/** GraphQL entry points. They follow the same role rules as the REST controller. */
@Controller
@RequiredArgsConstructor
public class OrderGraphQLResolver {

    private final OrderService orderService;

    @QueryMapping
    public OrderResponse order(@Argument String orderId) {
        return orderService.getOrder(orderId);
    }

    @QueryMapping
    @PreAuthorize("hasRole('ADMIN') or authentication.name == #customerId")
    public List<OrderResponse> customerOrders(@Argument String customerId) {
        return orderService.getCustomerOrders(customerId);
    }

    @QueryMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    public List<OrderResponse> orders() {
        return orderService.getAllOrders();
    }

    @MutationMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public OrderResponse createOrder(@Argument CreateOrderInput input) {
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerId(input.getCustomerId());
        request.setRestaurantId(input.getRestaurantId());
        request.setBranchId(input.getBranchId());
        request.setItems(input.getItems());
        request.setDeliveryAddress(input.getDeliveryAddress());
        request.setPaymentMethod(input.getPaymentMethod());
        request.setNotes(input.getNotes());

        return orderService.createOrder(request);
    }

    @MutationMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER', 'DELIVERY_DRIVER')")
    public OrderResponse updateOrderStatus(
            @Argument String orderId, @Argument OrderStatus status, @Argument String note) {
        return orderService.updateOrderStatus(orderId, status, note);
    }

    @MutationMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public OrderResponse cancelOrder(@Argument String orderId) {
        return orderService.cancelOrder(orderId);
    }
}
