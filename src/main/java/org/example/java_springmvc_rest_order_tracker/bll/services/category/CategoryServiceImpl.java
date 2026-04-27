package org.example.java_springmvc_rest_order_tracker.bll.services.category;

import lombok.RequiredArgsConstructor;
import org.example.java_springmvc_rest_order_tracker.dal.entities.Category;
import org.example.java_springmvc_rest_order_tracker.dal.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category findById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    @Override
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public void delete(UUID id) {
        categoryRepository.deleteById(id);
    }
}