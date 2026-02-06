package com.microservices.gateway.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EnrollmentRequestDTO {


        // --- DATOS PRINCIPALES DE INSCRIPCIÓN (Para Microservicio Enrollment) ---
       // private String eventId;             // ID único del evento (UUID)
        @NotNull
        @Positive
        private Long courseId;              // ID del curso comprado

        @NotNull
        @Positive
        private Long userId;
        // ID del usuario que compra (Enrollment)

        @NotNull(message = "La fecha de inscripción no puede ser nula.")
        private LocalDateTime enrollmentDate; // Fecha/hora en que se inició la inscripción

        // --- DATOS DE LA TRANSACCIÓN / PAGO (Para Microservicio Pagos) ---
        @NotNull(message = "El monto total no puede ser nulo.")
        @DecimalMin(value = "0.01", message = "El monto total debe ser mayor a cero.")
        private Double amountTotal;              // Cantidad total a pagar (Pagos)

        @NotBlank(message = "La moneda no puede estar vacía.")
        @Size(min = 3, max = 3, message = "La moneda debe usar el formato de 3 letras (ej. USD).")
        private String currency;            // Moneda (ej: "USD", "COP")

        @NotBlank(message = "El método de pago no puede estar vacío.")
        private String paymentMethod;

        // Tipo de tarjeta o método usado
        //private String transactionReference; // Referencia interna de la transacción (Pagos)

        // Opcional: Podrías incluir el DTO del usuario simplificado si el servicio de Pagos lo necesita.
        // private SimpleUserDTO studentDetails;
    }

