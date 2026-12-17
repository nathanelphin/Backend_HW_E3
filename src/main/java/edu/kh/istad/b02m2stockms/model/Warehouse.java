package edu.kh.istad.b02m2stockms.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="warehouses")
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(length=100, nullable = false, unique = true)
    private String name;
    @Column(length=100, nullable = false, unique = true)
    private String locationAddress;
    @Column(length=100, nullable = false, unique = true)
    private String locationMap;
    @Column(length=100, nullable = false, unique = true)
    private Instant createdAT;
    @Column(length=100, nullable = false, unique = true)
    private Instant updatedAT;
}
