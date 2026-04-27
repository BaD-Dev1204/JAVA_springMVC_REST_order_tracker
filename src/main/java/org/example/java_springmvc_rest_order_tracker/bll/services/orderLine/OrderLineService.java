package org.example.java_springmvc_rest_order_tracker.bll.services.orderLine;

import org.example.java_springmvc_rest_order_tracker.dal.entities.OrderLine;

import java.util.List;
import java.util.UUID;

public interface OrderLineService {
    List<OrderLine> findAll();
    OrderLine findById(UUID id);
    OrderLine save(OrderLine orderLine);
    void delete(UUID id);
}