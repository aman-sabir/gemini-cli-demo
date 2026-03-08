package com.demo.orders;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class LegacyOrderProcessor {

    public static class Order {
        public String id;
        public String status;
        public double amount;
        public Customer customer;

        public Order(String id, String status, double amount, Customer customer) {
            this.id = id;
            this.status = status;
            this.amount = amount;
            this.customer = customer;
        }
    }

    public static class Customer {
        public String name;
        public boolean isActive;
        public Address address;

        public Customer(String name, boolean isActive, Address address) {
            this.name = name;
            this.isActive = isActive;
            this.address = address;
        }
    }

    public static class Address {
        public String country;

        public Address(String country) {
            this.country = country;
        }
    }

    /**
     * Legacy method to process orders.
     * Extracts total amount of "COMPLETED" orders for active customers in a specific country.
     */
    public double calculateTotalCompletedOrders(List<Order> orders, String targetCountry) {
        return Optional.ofNullable(orders)
                .map(List::stream)
                .orElse(java.util.stream.Stream.empty())
                .filter(Objects::nonNull)
                .filter(o -> "COMPLETED".equals(o.status))
                .filter(o -> o.customer != null && o.customer.isActive)
                .filter(o -> Optional.ofNullable(o.customer.address)
                        .map(a -> a.country)
                        .filter(c -> c.equals(targetCountry))
                        .isPresent())
                .mapToDouble(o -> o.amount)
                .sum();
    }
}
