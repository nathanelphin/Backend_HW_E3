//package edu.kh.istad.b02m2stockms.service.impl;
//
//import edu.kh.istad.b02m2stockms.model.Product;
//import edu.kh.istad.b02m2stockms.repository.ProductRepository;
//import edu.kh.istad.b02m2stockms.service.ProductServices;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//
//@Service
//@RequiredArgsConstructor
//public class ProductServiceImpl implements ProductServices {
//
//    private final ProductRepository productRepository;
//
//    @Override
//    public List<Product> findAvailableProducts(boolean isAvailable, int quantity) {
//        return productRepository.findAvailableProducts(isAvailable, quantity);
//    }
//
//    @Override
//    public List<Product> getAll() {
//        return productRepository.findAll();
//    }
//
//    @Override
//    public Product getById(Integer id) {
//        return productRepository.findById(id).orElseThrow();
//    }
//
//    @Override
//    public void deleteById(Integer id) {
//        productRepository.deleteById(id);
//    }
//
//    @Override
//    public Product insert(Product product) {
//        return productRepository.save(product);
//    }
//}
