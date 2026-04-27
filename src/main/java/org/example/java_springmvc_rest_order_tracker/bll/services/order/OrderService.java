package org.example.java_springmvc_rest_order_tracker.bll.services.order;

import org.example.java_springmvc_rest_order_tracker.dal.entities.Order;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    List<Order> findAll();
    Order findById(UUID id);
    Order save(Order order);
    void delete(UUID id);
}