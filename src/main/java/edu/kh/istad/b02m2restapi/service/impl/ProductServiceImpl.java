package edu.kh.istad.b02m2restapi.service.impl;

import edu.kh.istad.b02m2restapi.dto.UserResponseDTO;
import edu.kh.istad.b02m2restapi.model.Product;
import edu.kh.istad.b02m2restapi.model.User;
import edu.kh.istad.b02m2restapi.repository.ProductRepository;
import edu.kh.istad.b02m2restapi.service.ProductServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductServices {

    private final ProductRepository productRepository;

    @Override
    public List<Product> findAvailableProducts(boolean isAvailable, int quantity) {
        return productRepository.findAvailableProducts(isAvailable, quantity);
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product getById(Integer id) {
        return productRepository.findById(id).orElseThrow();
    }

    @Override
    public void deleteById(Integer id) {
        productRepository.deleteById(id);
    }

    @Override
    public Product insert(Product product) {
        return productRepository.save(product);
    }
}
