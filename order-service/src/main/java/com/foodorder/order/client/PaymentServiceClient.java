package com.foodorder.order.client;

import com.foodorder.order.dto.PaymentRequest;
import com.foodorder.order.dto.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Feign client used to call the Payment Service by its Eureka service ID
 * ("PAYMENT-SERVICE") instead of a hardcoded URL.
 */
@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentServiceClient {

    @PostMapping("/api/payments")
    PaymentResponse processPayment(@RequestBody PaymentRequest paymentRequest);
}
