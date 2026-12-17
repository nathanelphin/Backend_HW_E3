package edu.kh.istad.b02m2stockms.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Builder
@Table(name="y2m2_users")

//User usrAdmin = new User(UUID.randomUUID(), "Administrator", "admin", "slickback", true);
// so everything is already in line

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(length=50)
    private String name;
    @Column(length=50, nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String password;
    @Column(nullable = true)
    private Boolean isActive;
    @OneToOne(mappedBy = "user")
    private Customer customer;


}