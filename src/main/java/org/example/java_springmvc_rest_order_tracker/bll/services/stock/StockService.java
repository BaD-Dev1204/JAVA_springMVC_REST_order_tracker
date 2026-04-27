package org.example.java_springmvc_rest_order_tracker.bll.services.stock;

import org.example.java_springmvc_rest_order_tracker.dal.entities.Stock;

import java.util.List;
import java.util.UUID;

public interface StockService {
    List<Stock> findAll();
    Stock findById(UUID id);
    Stock save(Stock stock);
    void delete(UUID id);
}