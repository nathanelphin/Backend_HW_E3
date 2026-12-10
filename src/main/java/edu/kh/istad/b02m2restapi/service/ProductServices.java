package edu.kh.istad.b02m2restapi.service;


import edu.kh.istad.b02m2restapi.dto.UserResponseDTO;
import edu.kh.istad.b02m2restapi.model.Product;
import edu.kh.istad.b02m2restapi.model.User;

import java.util.List;
import java.util.UUID;

public interface ProductServices {

    List<Product> findAvailableProducts(boolean isAvailable, int quantity);

    List<Product> getAll();

    Product getById(Integer id);

    void deleteById(Integer id);

    Product insert(Product product);
}
