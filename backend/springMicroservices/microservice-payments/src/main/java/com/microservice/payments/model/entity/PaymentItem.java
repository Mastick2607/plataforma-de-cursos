package com.microservice.payments.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "payment_items")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Guardamos el ID del curso para referencia futura (Enrollment)
    @Column(name = "course_id", nullable = false)
    private Long courseId;

    // Guardamos el nombre y precio del curso al momento de la compra (Histórico)
    @Column(name = "course_name")
    private String courseName;



    @Column(name = "price", nullable = false)
    private BigDecimal price;

    /**
     * CAMPO AGREGADO: Cantidad de items.
     * Aunque para cursos suele ser 1, Stripe requiere este dato y permite
     * escalar el sistema a otros tipos de productos.
     */
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    /**
     * Relación inversa hacia el Maestro.
     * JoinColumn especifica el nombre de la FK en la tabla payment_items.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;
}
