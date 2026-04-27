package org.example.java_springmvc_rest_order_tracker.bll.services.product;

import org.example.java_springmvc_rest_order_tracker.dal.entities.Product;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    List<Product> findAll();
    Product findById(UUID id);
    Product save(Product product);
    void delete(UUID id);
}