package edu.kh.istad.b02m2stockms.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "stock_transaction")
public class StockTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warehouse warehouse;

    @Column(nullable = false)
    private Integer quantity;

    @Column(length = 150)
    private String note;

    @Column(length = 50)
    private String reference;

    @Enumerated(EnumType.STRING)
    private StockTransactionType type;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
}
