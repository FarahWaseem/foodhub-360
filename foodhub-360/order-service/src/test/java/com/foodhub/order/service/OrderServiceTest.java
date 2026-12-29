package com.foodhub.order.service;

import com.foodhub.order.client.CustomerServiceClient;
import com.foodhub.order.dto.CreateOrderRequest;
import com.foodhub.order.dto.CustomerDto;
import com.foodhub.order.dto.DeliveryAddressRequest;
import com.foodhub.order.dto.OrderItemRequest;
import com.foodhub.order.dto.OrderResponse;
import com.foodhub.order.entity.DeliveryAddress;
import com.foodhub.order.entity.Order;
import com.foodhub.order.enums.OrderStatus;
import com.foodhub.order.enums.PaymentMethod;
import com.foodhub.order.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerServiceClient customerServiceClient;

    @InjectMocks
    private OrderService orderService;

    private CreateOrderRequest createRequest;
    private CustomerDto customerDto;
    private Order order;

    @BeforeEach
    void setUp() {
        customerDto = new CustomerDto();
        customerDto.setCustomerId("cust-123");
        customerDto.setName("Ahmad Mohammed");
        customerDto.setEmail("ahmad@example.com");

        order = new Order("cust-123", "rest-001", "branch-001");
        order.setOrderId("order-123");
        order.setDeliveryAddress(new DeliveryAddress("123 Main Street", "Gaza", "+972599123456"));

        // Set up createRequest
        createRequest = new CreateOrderRequest();
        createRequest.setCustomerId("cust-123");
        createRequest.setRestaurantId("rest-001");
        createRequest.setBranchId("branch-001");
        createRequest.setPaymentMethod(PaymentMethod.CARD);
        createRequest.setNotes("Please deliver quickly");

        // Set up order items
        OrderItemRequest item1 = new OrderItemRequest();
        item1.setItemId("item-001");
        item1.setName("Burger");
        item1.setQuantity(2);
        item1.setUnitPrice(new BigDecimal("25.00"));
        item1.setSpecialInstructions("No onions");

        OrderItemRequest item2 = new OrderItemRequest();
        item2.setItemId("item-002");
        item2.setName("Fries");
        item2.setQuantity(1);
        item2.setUnitPrice(new BigDecimal("10.00"));

        ArrayList<OrderItemRequest> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);
        createRequest.setItems(items);

        // Set up delivery address
        DeliveryAddressRequest deliveryAddress = new DeliveryAddressRequest();
        deliveryAddress.setStreet("123 Main Street");
        deliveryAddress.setCity("Gaza");
        deliveryAddress.setPostalCode("12345");
        deliveryAddress.setPhone("+972599123456");
        createRequest.setDeliveryAddress(deliveryAddress);
    }

    @Test
    void createOrder_Success() {
        // Given
        when(customerServiceClient.getCustomer("cust-123")).thenReturn(customerDto);
        when(orderRepository.save(any(Order.class))).thenAnswer(call -> call.getArgument(0));

        // When
        OrderResponse response = orderService.createOrder(createRequest);

        // Then
        // 60.00 for the items, 9.00 tax and 5.00 delivery
        assertEquals(0, new BigDecimal("74.00").compareTo(response.getTotal()));
        assertEquals(OrderStatus.PENDING, response.getStatus());
        assertEquals(2, response.getItems().size());
        verify(customerServiceClient).updateLoyaltyPoints("cust-123", 74);
    }

    @Test
    void getOrder_Success() {
        // Given
        when(orderRepository.findById("order-123")).thenReturn(Optional.of(order));

        // When
        OrderResponse response = orderService.getOrder("order-123");

        // Then
        assertNotNull(response);
        assertEquals(order.getOrderId(), response.getOrderId());
    }

    @Test
    void updateOrderStatus_Success() {
        // Given
        when(orderRepository.findById("order-123")).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // When
        OrderResponse response = orderService.updateOrderStatus("order-123", OrderStatus.CONFIRMED, "Order confirmed");

        // Then
        assertNotNull(response);
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
        verify(orderRepository).save(order);
    }
}