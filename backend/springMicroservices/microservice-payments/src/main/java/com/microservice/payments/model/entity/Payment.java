package com.microservice.payments.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "payments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- IDEMPOTENCIA (CRÍTICO) ---
//    @Column(name = "event_id", unique = true, nullable = false)
//    private String eventId;


    // --- REFERENCIA DE LA VENTA ---
    @Column(name = "user_id", nullable = false)
    private Long userId;

   // @Column(name = "course_id", nullable = false)
   // private Long courseId; esto se va a la entidad paymentItems

    /**
     * RELACIÓN MAESTRO-DETALLE
     * - mappedBy: Indica que el campo 'payment' en PaymentItem es el dueño de la relación.
     * - CascadeType.ALL: Permite guardar Payment y sus PaymentItems en una sola llamada al repository.
     * - orphanRemoval: Si se quita un item de esta lista, se borra físicamente de la tabla payment_items.
     */
    @OneToMany(mappedBy = "payment", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PaymentItem> items = new ArrayList<>();

    /**
     * MÉTODO HELPER (Crucial para JPA/Hibernate)
     * Sincroniza ambos lados de la relación bidireccional.
     */
    public void addPaymentItem(PaymentItem item) {
        if (items == null) items = new ArrayList<>();
        items.add(item);
        item.setPayment(this);
    }


    @Column(name = "stripe_transaction_id", unique = true)
    private String stripeTransactionId;

    // Usamos el enrollmentDate como la fecha de la transacción
    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;

//    @Column(name = "quantity")
//    private Integer quantity; esto se va a la entidad paymentItems

    // --- DATOS PRINCIPALES DEL PAGO ---
    @Column(name = "amount_total")
    private BigDecimal amountTotal;

    @Column(name = "currency", length = 3)
    private String currency;

    @Column(name = "payment_method" )
    private String paymentMethod;

    // --- ESTADO Y AUDITORÍA ---
    @Enumerated(EnumType.STRING)
    @Column(name = "status",
            columnDefinition = "VARCHAR(20) DEFAULT 'COMPLETED'") // Asumimos COMPLETED si el evento es emitido
    @Builder.Default
    private PaymentStatus status = PaymentStatus.PENDING;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
