package com.example.service;

import java.util.List;

public class OrderService {

    private final OrderRepository repository;
    private final PriceCalculator calculator;

    public OrderService(OrderRepository repository, PriceCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public Order createOrder(List<Item> items) {
        if(items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Items list is empty");
        }
        double total = calculator.calculate(items);
        Order order = new Order();
        order.setItems(items);
        order.setTotal(total);
        // Присвоим id для примера
        order.setId(1L);
        return repository.save(order);
    }
}
