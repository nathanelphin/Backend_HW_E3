package edu.kh.istad.b02m2restapi.controller;

import edu.kh.istad.b02m2restapi.model.Category;
import edu.kh.istad.b02m2restapi.model.Product;
import edu.kh.istad.b02m2restapi.service.CategoryServices;
import edu.kh.istad.b02m2restapi.service.ProductServices;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor

public class CategoryController {

    private final CategoryServices categoryServices;

    @GetMapping("/filter")
    public ResponseEntity<List<Category>> filterCategories(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction,
            @RequestParam(defaultValue = "id,name") String[] sortBy
    ) {
        Sort sort = Sort.by(direction, sortBy);
        List<Category> categories = categoryServices.filterCategories(name, sort);
        return ResponseEntity.ok(categories);
    }

    @GetMapping
    public List<Category> getAll() {
        return categoryServices.getAll();
    }


    @GetMapping("/{id}")
    public Category getById(@PathVariable Integer id) {

        return categoryServices.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        categoryServices.deleteById(id);
    }

    @PostMapping
    public Category insert(@RequestBody Category category) {

        return categoryServices.insert(category);
    }

}
