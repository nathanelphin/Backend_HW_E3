//package edu.kh.istad.b02m2stockms.controller;
//
//import edu.kh.istad.b02m2stockms.model.Product;
//import edu.kh.istad.b02m2stockms.service.ProductServices;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//
//@RestController
//@RequestMapping("/api/v1/product")
//@RequiredArgsConstructor
//
//public class ProductController {
//
//    private final ProductServices productServices;
//
//    @GetMapping
//    public List<Product> getAll() {
//        return productServices.getAll();
//    }
//
//    @GetMapping("/{id}")
//    public Product getById(@PathVariable Integer id) {
//
//        return productServices.getById(id);
//    }
//
//
//    @GetMapping("/available")
//    public ResponseEntity<List<Product>> getAvailableProducts(
//            @RequestParam(defaultValue = "true") boolean isAvailable,
//            @RequestParam(defaultValue = "10") int quantity
//    ) {
//        List<Product> products = productServices.findAvailableProducts(isAvailable, quantity);
//        return ResponseEntity.ok(products);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteById(@PathVariable Integer id) {
//        productServices.deleteById(id);
//    }
//
//    @PostMapping
//    public Product insert(@RequestBody Product product) {
//
//        return productServices.insert(product);
//    }
//
//}
