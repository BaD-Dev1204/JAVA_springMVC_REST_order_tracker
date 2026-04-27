package org.example.java_springmvc_rest_order_tracker.bll.services.category;

import org.example.java_springmvc_rest_order_tracker.dal.entities.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> findAll();
    Category findById(UUID id);
    Category save(Category category);
    void delete(UUID id);
}