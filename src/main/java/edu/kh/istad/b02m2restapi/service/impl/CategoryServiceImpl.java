package edu.kh.istad.b02m2restapi.service.impl;

import edu.kh.istad.b02m2restapi.model.Category;
import edu.kh.istad.b02m2restapi.model.Product;
import edu.kh.istad.b02m2restapi.repository.CategoryRepository;
import edu.kh.istad.b02m2restapi.repository.ProductRepository;
import edu.kh.istad.b02m2restapi.service.CategoryServices;
import edu.kh.istad.b02m2restapi.service.ProductServices;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryServices {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> filterCategories(String name, Sort sort) {
        return categoryRepository.filterCategories(name, sort);
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getById(Integer id) {
        return categoryRepository.findById(id).orElseThrow();
    }

    @Override
    public void deleteById(Integer id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public Category insert(Category category) {
        return categoryRepository.save(category);
    }
}
