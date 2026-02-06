package com.microservice.shared.event;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseEnrollmentEventDTO {

    private String eventId;
    private List<Long> courseIds;              // ID's del curso comprado
    private Long userId;
    private LocalDateTime enrollmentDate; // Fecha/hora en que se inició la inscripción
    private Double amountTotal;              // Cantidad total a pagar (Pagos)
    private String currency;            // Moneda (ej: "USD", "COP")
    private String paymentMethod;
}
