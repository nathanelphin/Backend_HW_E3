package edu.kh.istad.b02m2stockms.service.impl;

import edu.kh.istad.b02m2stockms.model.Category;
import edu.kh.istad.b02m2stockms.repository.CategoryRepository;
import edu.kh.istad.b02m2stockms.service.CategoryServices;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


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
