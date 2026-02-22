package com.zeta.service;

public class OrderService {
	// Hardcoded secret (Security issue)
    //private String apiKey = "12345-SECRET-KEY";

    public int calculateTotal(int price, int quantity, boolean isPremiumUser) {
        int total = 0;
        
        // High complexity + code smell
        if (price > 0) {
            if (quantity > 0) {
                total = price * quantity;

                if (isPremiumUser == true) { // bad boolean check
                    total = total - (total * 10 / 100);
                } else {
                    total = total;
                }
            }
        }

        // Duplicate logic (Sonar duplication warning)
        if (isPremiumUser == true) {
            total = total - (total * 10 / 100);
        }

        return total;
    }
    
    public void processOrder(String orderId) {
        // Null pointer risk (Bug)
        if (orderId.equals("123")) {
            System.out.println("Processing order");
        }
    }


}