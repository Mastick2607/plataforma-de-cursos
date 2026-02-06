package com.microservice.payments.controller;

import com.microservice.payments.model.dto.PaymentRequest;
import com.microservice.payments.model.dto.StripeResponse;
import com.microservice.payments.service.PaymentServiceImpl;
import com.stripe.exception.StripeException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentServiceImpl paymentService;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> createCheckoutSession(@Valid @RequestBody PaymentRequest request) {

        StripeResponse stripeResponse = paymentService.initiatePayment(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(stripeResponse);
    }


    // Controlador para manejar la redirección de Stripe después de un pago exitoso
    @GetMapping("/success")
    public ResponseEntity<String> paymentSuccess() {
        // En una aplicación real, esto redirigiría a una página HTML de éxito
        return ResponseEntity.ok("Pago exitoso! La transacción está siendo procesada.");
   //  return new RedirectView(frontendUrl + "/payment/success");
    }

    // Controlador para manejar la redirección de Stripe después de la cancelación
    @GetMapping("/cancel")
    public ResponseEntity<String> paymentCancelled() {
        // En una aplicación real, esto redirigiría a una página HTML de error/cancelación
        return ResponseEntity.badRequest().body("Pago cancelado. Por favor, inténtelo de nuevo.");
   // return new RedirectView(frontendUrl + "/payment/cancel");
    }

}

