package com.microservice.payments.persistence;


import com.microservice.payments.model.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository <Payment, Long> {
    Optional <Payment> findByStripeTransactionId(String  stripeId);


}
