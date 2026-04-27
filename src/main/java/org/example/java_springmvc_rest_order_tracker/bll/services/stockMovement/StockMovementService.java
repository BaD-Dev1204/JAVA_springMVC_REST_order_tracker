package org.example.java_springmvc_rest_order_tracker.bll.services.stockMovement;

import org.example.java_springmvc_rest_order_tracker.dal.entities.StockMovement;

import java.util.List;
import java.util.UUID;

public interface StockMovementService {
    List<StockMovement> findAll();
    StockMovement findById(UUID id);
    StockMovement save(StockMovement movement);
    void delete(UUID id);
}