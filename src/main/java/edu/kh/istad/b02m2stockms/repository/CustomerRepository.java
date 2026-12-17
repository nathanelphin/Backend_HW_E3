package edu.kh.istad.b02m2stockms.repository;

import edu.kh.istad.b02m2stockms.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID>{


}


