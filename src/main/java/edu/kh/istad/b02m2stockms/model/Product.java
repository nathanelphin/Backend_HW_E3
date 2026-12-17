package edu.kh.istad.b02m2stockms.model;

import jakarta.persistence.*;
import kh.edu.istad.b02m2stockms.model.Supplier;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="y2m2_products")


public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length=100, nullable = false)
    private String name;
    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal priceOut;

    @Column(nullable = false)
    private Boolean isAvailable;

    private Integer alertQuantity;

    private String unitOfMeasurement;

    @ManyToOne
    private Category category;

    @ManyToOne
    private Supplier supplier;


}
