package edu.kh.istad.b02m2stockms.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="purchase_order")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String po_number;

    @Column(nullable = false, length = 50)
    private String status;

    @OneToMany(mappedBy = "purchaseOrder")
    private List<PurchaseOrderDetail> details = new ArrayList<>();

    @ManyToOne
    private Supplier supplier;

    @Column(nullable = false)
    private LocalDate order_date;

    @Column(nullable = false)
    private LocalDate expected_date;

    @Column(nullable = false)
    private BigDecimal total_amount;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;



}
