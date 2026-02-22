package com.zeta;

import com.zeta.service.OrderService;

/**
 * Hello world!
 *
 */
public class App 
{
	  public static void main(String[] args) {

	        OrderService orderService = new OrderService();

	        int price = 100;
	        int quantity = 2;
	        boolean isPremiumUser = true;

	        int totalAmount = orderService.calculateTotal(price, quantity, isPremiumUser);

	        System.out.println("Total Order Amount: " + totalAmount);

	        // Simulate order processing
	        orderService.processOrder("ORD-123");

	        // This will help demonstrate null handling issues in SonarQube
	        try {
	            orderService.processOrder(null);
	        } catch (Exception e) {
	            System.out.println("Exception occurred while processing order: " + e.getMessage());
	        }
	    }
	}
