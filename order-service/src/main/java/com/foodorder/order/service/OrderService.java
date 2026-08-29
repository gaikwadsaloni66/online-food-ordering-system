package com.foodorder.order.service;

import com.foodorder.order.client.PaymentServiceClient;
import com.foodorder.order.dto.PaymentRequest;
import com.foodorder.order.dto.PaymentResponse;
import com.foodorder.order.entity.Order;
import com.foodorder.order.entity.OrderStatus;
import com.foodorder.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentServiceClient paymentServiceClient;

    /**
     * Places an order: saves it as PLACED, calls the Payment Service to
     * charge the customer, then updates the order status based on the result.
     */
    public Order placeOrder(Order order) {
        order.setStatus(OrderStatus.PLACED);
        Order savedOrder = orderRepository.save(order);

        try {
            PaymentRequest paymentRequest = new PaymentRequest(
                    savedOrder.getId(), savedOrder.getUserId(), savedOrder.getTotalAmount());
            PaymentResponse paymentResponse = paymentServiceClient.processPayment(paymentRequest);

            if ("SUCCESS".equalsIgnoreCase(paymentResponse.getStatus())) {
                savedOrder.setStatus(OrderStatus.CONFIRMED);
            } else {
                savedOrder.setStatus(OrderStatus.PAYMENT_FAILED);
            }
        } catch (Exception e) {
            savedOrder.setStatus(OrderStatus.PAYMENT_FAILED);
        }

        return orderRepository.save(savedOrder);
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id: " + id));
    }

    public Order updateOrderStatus(Long id, OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void cancelOrder(Long id) {
        Order order = getOrderById(id);
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
