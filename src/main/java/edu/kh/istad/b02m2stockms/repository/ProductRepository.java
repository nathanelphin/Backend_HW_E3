package edu.kh.istad.b02m2stockms.repository;

import edu.kh.istad.b02m2stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{



//    @Query("""
//    SELECT p
//    FROM Product AS p
//    Where p.isAvailable = ?1 AND p.quantity > ?2
//""")
//    List<Product> findAvailableProducts(Boolean isAvailable,
//                                        Integer quantity);
}


