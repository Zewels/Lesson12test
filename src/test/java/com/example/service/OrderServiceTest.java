package com.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private PriceCalculator calculator;

    @InjectMocks
    private OrderService service;

    @Test
    void createOrder_shouldCreateNewOrder() {
        List<Item> items = List.of(new Item("A", 100), new Item("B", 200));

        when(calculator.calculate(items)).thenReturn(300.0);

        Order savedOrder = new Order();
        savedOrder.setId(1L);
        savedOrder.setItems(items);
        savedOrder.setTotal(300.0);

        when(repository.save(any(Order.class))).thenReturn(savedOrder);

        Order result = service.createOrder(items);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(300.0, result.getTotal());
        assertEquals(2, result.getItems().size());

        verify(repository, times(1)).save(any(Order.class));
        verify(calculator, times(1)).calculate(items);
    }

    @Test
    void createOrder_shouldThrowException_whenItemsIsEmpty() {
        List<Item> items = List.of();

        // Не используем ненужный стаббинг
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> service.createOrder(items));

        assertEquals("Items list is empty", exception.getMessage());
        verify(repository, never()).save(any(Order.class));
        // calculator.calculate не вызывается, поэтому мок не нужен
    }
}
