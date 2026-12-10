package edu.kh.istad.b02m2restapi;

import edu.kh.istad.b02m2restapi.model.Category;
import edu.kh.istad.b02m2restapi.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Sort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories() {
        String name = "nic";
        org.springframework.data.domain.Sort sort = Sort.by(Sort.Direction.ASC, "id", "name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category Found: " + category.getId() + " _ " + category.getName());
        });
    }
}
