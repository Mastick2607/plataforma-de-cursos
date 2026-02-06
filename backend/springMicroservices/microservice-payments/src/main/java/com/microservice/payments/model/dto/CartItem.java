package com.microservice.payments.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public  class CartItem {

    @NotNull(message = "El ID del curso es obligatorio")
    private Long courseId;

    // El nombre del curso es necesario para el Line Item de Stripe
    @NotBlank(message = "El nombre del curso no puede estar vacío.")
    @Size(min = 2, max = 100, message = "El nombre del curso debe tener entre 2 y 100 caracteres.")
    private String courseName;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private BigDecimal price;


    @NotNull(message = "La cantidad no puede ser nula.")
    @Min(value = 1, message = "La cantidad mínima debe ser 1.")
    @Max(value = 999, message = "La cantidad no puede exceder las 99 unidades.")
    private Integer quantity;
}
