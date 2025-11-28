package com.example.service;

import java.util.List;

public class Order {
    private Long id;
    private List<Item> items;
    private double total;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
