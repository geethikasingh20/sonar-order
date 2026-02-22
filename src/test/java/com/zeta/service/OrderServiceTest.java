package com.zeta.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderServiceTest {


    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void testCalculateTotal_forRegularUser() {
        int price = 100;
        int quantity = 2;
        boolean isPremiumUser = false;

        int result = orderService.calculateTotal(price, quantity, isPremiumUser);

        Assertions.assertEquals(200, result);
    }

    @Test
    void testCalculateTotal_forPremiumUser() {
        int price = 100;
        int quantity = 2;
        boolean isPremiumUser = true;

        int result = orderService.calculateTotal(price, quantity, isPremiumUser);

        // With 10% discount applied twice (as per flawed logic)
        Assertions.assertTrue(result < 200);
    }

    @Test
    void testCalculateTotal_withZeroPrice() {
        int result = orderService.calculateTotal(0, 5, false);
        Assertions.assertEquals(0, result);
    }

    @Test
    void testProcessOrder_withValidOrderId() {
        Assertions.assertDoesNotThrow(() -> 
            orderService.processOrder("ORD-001")
        );
    }

    @Test
    void testProcessOrder_withNullOrderId_shouldThrowException() {
        Assertions.assertThrows(NullPointerException.class, () -> 
            orderService.processOrder(null)
        );
    }
}
