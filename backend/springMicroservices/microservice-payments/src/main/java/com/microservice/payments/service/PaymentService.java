package com.microservice.payments.service;

import com.microservice.payments.model.dto.PaymentRequest;
import com.microservice.payments.model.dto.StripeResponse;
import com.microservice.payments.model.entity.Payment;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;

public interface PaymentService {
   // Payment save(Payment payment);

    void handleSucessfulPayment(Session session);

   StripeResponse initiatePayment(PaymentRequest request) throws StripeException;



}
