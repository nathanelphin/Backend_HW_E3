package edu.kh.istad.b02m2stockms;

import edu.kh.istad.b02m2stockms.model.Product;
import edu.kh.istad.b02m2stockms.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProducts() {

        List<Product> products = productRepository.findAvailableProducts(
                true,
                10
        );
        products.forEach(product -> {
            IO.println("Product found: " + product.getId() + " - " + product.getName());
        });

    }
}