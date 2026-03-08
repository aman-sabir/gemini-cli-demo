package com.demo.orders;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LegacyOrderProcessorTest {

    @Test
    public void testCalculateTotalCompletedOrders() {
        LegacyOrderProcessor processor = new LegacyOrderProcessor();

        LegacyOrderProcessor.Address addressUS = new LegacyOrderProcessor.Address("US");
        LegacyOrderProcessor.Address addressUK = new LegacyOrderProcessor.Address("UK");
        LegacyOrderProcessor.Address nullAddress = null; // Intentional error setup

        LegacyOrderProcessor.Customer customer1 = new LegacyOrderProcessor.Customer("Alice", true, addressUS);
        LegacyOrderProcessor.Customer customer2 = new LegacyOrderProcessor.Customer("Bob", true, addressUK);
        LegacyOrderProcessor.Customer customer3 = new LegacyOrderProcessor.Customer("Charlie", true, nullAddress); // Intentional error

        LegacyOrderProcessor.Order order1 = new LegacyOrderProcessor.Order("O1", "COMPLETED", 100.0, customer1);
        LegacyOrderProcessor.Order order2 = new LegacyOrderProcessor.Order("O2", "PENDING", 50.0, customer1);
        LegacyOrderProcessor.Order order3 = new LegacyOrderProcessor.Order("O3", "COMPLETED", 200.0, customer2);
        
        // This order will cause a NullPointerException in the refactored code if not handled properly, 
        // or we can intentionally break the legacy code by passing a null order list.
        // Let's create an assertion failure to demonstrate RCA.
        LegacyOrderProcessor.Order order4 = new LegacyOrderProcessor.Order("O4", "COMPLETED", 300.0, customer3);

        List<LegacyOrderProcessor.Order> orders = Arrays.asList(order1, order2, order3, order4);

        double totalUS = processor.calculateTotalCompletedOrders(orders, "US");
        
        assertEquals(100.0, totalUS, "Total for US completed orders is incorrect.");
    }

    @Test
    public void testNullSafety() {
        LegacyOrderProcessor processor = new LegacyOrderProcessor();
        
        // 1. Null orders list
        assertEquals(0.0, processor.calculateTotalCompletedOrders(null, "US"), "Should handle null orders list");
        
        // 2. List containing null elements
        List<LegacyOrderProcessor.Order> ordersWithNulls = Arrays.asList(
            null,
            new LegacyOrderProcessor.Order("O1", "COMPLETED", 100.0, null),
            new LegacyOrderProcessor.Order("O2", "COMPLETED", 200.0, 
                new LegacyOrderProcessor.Customer("Alice", true, null))
        );
        assertEquals(0.0, processor.calculateTotalCompletedOrders(ordersWithNulls, "US"), "Should handle null elements and fields");
        
        // 3. Null target country
        LegacyOrderProcessor.Address addressUS = new LegacyOrderProcessor.Address("US");
        LegacyOrderProcessor.Customer customer1 = new LegacyOrderProcessor.Customer("Alice", true, addressUS);
        List<LegacyOrderProcessor.Order> orders = Arrays.asList(
            new LegacyOrderProcessor.Order("O1", "COMPLETED", 100.0, customer1)
        );
        assertEquals(0.0, processor.calculateTotalCompletedOrders(orders, null), "Should handle null target country");
    }

    @Test
    public void testInactiveCustomer() {
        LegacyOrderProcessor processor = new LegacyOrderProcessor();
        LegacyOrderProcessor.Address addressUS = new LegacyOrderProcessor.Address("US");
        LegacyOrderProcessor.Customer inactiveCustomer = new LegacyOrderProcessor.Customer("Alice", false, addressUS);
        List<LegacyOrderProcessor.Order> orders = Arrays.asList(
            new LegacyOrderProcessor.Order("O1", "COMPLETED", 100.0, inactiveCustomer)
        );
        assertEquals(0.0, processor.calculateTotalCompletedOrders(orders, "US"), "Should ignore inactive customers");
    }
}
