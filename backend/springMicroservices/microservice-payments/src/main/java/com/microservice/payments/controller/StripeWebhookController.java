package com.microservice.payments.controller;

import com.microservice.payments.service.PaymentServiceImpl;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.stripe.model.Event;

@RestController
@RequestMapping("/api/payments/webhook")
@RequiredArgsConstructor
@Slf4j
public class StripeWebhookController {

    private final PaymentServiceImpl paymentService;
    @Value("${stripe.webhook.secret}")
    private String webhookSecret;

    @PostMapping
    public ResponseEntity<String> handleStripeEvent(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader) {

        Event event;
        try {

            // **IMPORTANTE: En producción, se debe usar Webhook.constructEvent() para verificar la firma**
            // Aquí usamos el método simple por ser un ejemplo:
            // event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
            // event = Event.GSON.fromJson(payload,Event.class); toco cambiarlo por el de producccion por que estaba
            //ocacionando un error

            event = Webhook.constructEvent(payload, sigHeader, webhookSecret);

        } catch (SignatureVerificationException e) {
            // Si la firma no coincide, es una petición maliciosa: DEVOLVER 403
            log.error("Firma de Stripe inválida: {}", e.getMessage());
            return ResponseEntity.status(403).body("Firma inválida.");

        } catch (Exception e) {
            // Manejar otros errores de parsing
            log.error("Error al procesar el webhook: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Payload inválido o incompleto.");
        }

        // 2. Procesar el evento
        if ("checkout.session.completed".equals(event.getType())) {
            Session session = (Session) event.getDataObjectDeserializer()
                    .getObject()
                    .orElse(null);

            if (session != null) {
                try {
                    paymentService.handleSucessfulPayment(session);
                    log.info("Procesamiento de webhook exitoso para sesión: {}", session.getId());

                } catch (Exception e) {
                    log.error("Error al procesar el pago exitoso en el servicio: {}", e.getMessage(), e);
                    // Devolver un 500 para que Stripe reintente la entrega
                    return ResponseEntity.internalServerError().body("Error interno en el procesamiento.");
                }
            }

        }
        // Devolver 200 OK es obligatorio para Stripe.
        return ResponseEntity.ok().build();
    }
}