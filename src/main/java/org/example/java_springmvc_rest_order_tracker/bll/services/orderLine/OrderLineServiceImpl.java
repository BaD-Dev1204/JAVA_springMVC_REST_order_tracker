package org.example.java_springmvc_rest_order_tracker.bll.services.orderLine;

import lombok.RequiredArgsConstructor;
import org.example.java_springmvc_rest_order_tracker.dal.entities.OrderLine;
import org.example.java_springmvc_rest_order_tracker.dal.repositories.OrderLineRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderLineServiceImpl implements OrderLineService {

    private final OrderLineRepository orderLineRepository;

    @Override
    public List<OrderLine> findAll() {
        return orderLineRepository.findAll();
    }

    @Override
    public OrderLine findById(UUID id) {
        return orderLineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderLine not found"));
    }

    @Override
    public OrderLine save(OrderLine orderLine) {
        return orderLineRepository.save(orderLine);
    }

    @Override
    public void delete(UUID id) {
        orderLineRepository.deleteById(id);
    }
}