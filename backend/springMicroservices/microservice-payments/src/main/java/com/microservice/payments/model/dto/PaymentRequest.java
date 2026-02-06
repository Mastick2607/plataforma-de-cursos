package com.microservice.payments.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {

    @NotNull(message = "El ID de usuario no puede ser nulo.")
    @Min(value = 1, message = "El ID de usuario debe ser un número positivo.")
    private Long userId;        // ID del Estudiante

    @NotNull(message = "El ID del curso no puede ser nulo, Debe enviar al menos un ID de curso")
    //private Long courseId;      // ID del Curso
    private List<Long> courseIds; // Se usa para validar inscripciones previas y enviar a Kafka

    @NotEmpty(message = "La lista de items no puede estar vacía")
    @Valid
    private List<CartItem> items; // Se usa para generar los LineItems de Stripe (nombre y precio etc del course o courses)



    // --- Información Financiera ---

    @NotNull(message = "El monto total no puede ser nulo.")
    @DecimalMin(value = "0.01", inclusive = true, message = "El monto total debe ser mayor a cero.")
    // Usamos BigDecimal para precisión en moneda
    private BigDecimal amountTotal;

    @NotBlank(message = "La moneda no puede estar vacía.")
    @Size(min = 3, max = 3, message = "La moneda debe ser un código de 3 letras (ej: USD, EUR).")
    @Pattern(regexp = "^[A-Z]{3}$", message = "La moneda debe contener solo letras mayúsculas (ej: USD).")
    private String currency;    // Moneda (ej: "usd")
}
