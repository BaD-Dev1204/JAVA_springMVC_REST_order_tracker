package org.example.java_springmvc_rest_order_tracker.bll.services.stock;

import lombok.RequiredArgsConstructor;
import org.example.java_springmvc_rest_order_tracker.dal.entities.Stock;
import org.example.java_springmvc_rest_order_tracker.dal.repositories.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;

    @Override
    public List<Stock> findAll() {
        return stockRepository.findAll();
    }

    @Override
    public Stock findById(UUID id) {
        return stockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock not found"));
    }

    @Override
    public Stock save(Stock stock) {
        return stockRepository.save(stock);
    }

    @Override
    public void delete(UUID id) {
        stockRepository.deleteById(id);
    }
}