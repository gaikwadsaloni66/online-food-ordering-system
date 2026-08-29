package com.foodorder.payment.service;

import com.foodorder.payment.dto.PaymentRequestDto;
import com.foodorder.payment.dto.PaymentResponseDto;
import com.foodorder.payment.entity.Payment;
import com.foodorder.payment.entity.PaymentStatus;
import com.foodorder.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    /**
     * Simulates processing a payment for an order. In a real system this
     * would integrate with a payment gateway (Razorpay, Stripe, etc.).
     */
    public PaymentResponseDto processPayment(PaymentRequestDto request) {
        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());

        boolean success = request.getAmount() != null && request.getAmount() > 0;
        payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        payment.setTransactionRef(success ? "TXN-" + UUID.randomUUID() : null);

        Payment savedPayment = paymentRepository.save(payment);

        return new PaymentResponseDto(
                savedPayment.getId(),
                savedPayment.getStatus().name(),
                savedPayment.getTransactionRef());
    }

    public Payment getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new IllegalArgumentException("No payment found for order id: " + orderId));
    }
}
