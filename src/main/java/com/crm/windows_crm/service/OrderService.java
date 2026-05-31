package com.crm.windows_crm.service;

import com.crm.windows_crm.entity.Order;
import com.crm.windows_crm.repository.OrderRepository;
import com.crm.windows_crm.repository.WarehouseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final WarehouseRepository warehouseRepository;

    public OrderService(OrderRepository orderRepository,
                        WarehouseRepository warehouseRepository) {
        this.orderRepository = orderRepository;
        this.warehouseRepository = warehouseRepository;
    }

    public Order save(Order order) {
        order.setStatus("NEW");
        return orderRepository.save(order);
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
