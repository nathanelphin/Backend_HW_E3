package edu.kh.istad.b02m2restapi.service;


import edu.kh.istad.b02m2restapi.model.Category;
import edu.kh.istad.b02m2restapi.model.Product;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.UUID;

public interface CategoryServices {

    List<Category> filterCategories(String name, Sort sort);

    List<Category> getAll();

    Category getById(Integer id);

    void deleteById(Integer id);

    Category insert(Category category);
}
