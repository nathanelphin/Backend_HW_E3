package edu.kh.istad.b02m2stockms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    @Column(length=100, nullable = false, unique = true)
    private String name;
    @Column(length=100, nullable = false, unique = true)
    private String phoneNumber;
    @Column(length=100, nullable = false, unique = true)
    private String email;
    @Column(length=100, nullable = false, unique = true)
    private String address;
    @Column(length=100, nullable = false, unique = true)
    private Instant createdAT;
    @Column(length=100, nullable = false, unique = true)
    private Instant updatedAT;
}

