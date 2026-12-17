package edu.kh.istad.b02m2stockms.service;


import edu.kh.istad.b02m2stockms.model.Category;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryServices {

    List<Category> filterCategories(String name, Sort sort);

    List<Category> getAll();

    Category getById(Integer id);

    void deleteById(Integer id);

    Category insert(Category category);
}
