package com.example.service;

import java.util.List;

public class PriceCalculator {
    public double calculate(List<Item> items) {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }
}
