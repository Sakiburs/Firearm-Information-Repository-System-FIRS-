package com.firs.project.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntityModelTest {

    @Test
    void orderAddItemMaintainsBothSidesOfRelationship() {
        Order order = new Order();
        OrderItem item = new OrderItem();

        order.addItem(item);

        assertEquals(1, order.getItems().size());
        assertSame(item, order.getItems().get(0));
        assertSame(order, item.getOrder());
    }

    @Test
    void productStoresAndReturnsItsFields() {
        Product product = new Product();
        product.setName("Sample Product");
        product.setBrand("Sample Brand");
        product.setCategory("Sample Category");
        product.setPrice(12.5);

        assertEquals("Sample Product", product.getName());
        assertEquals("Sample Brand", product.getBrand());
        assertEquals("Sample Category", product.getCategory());
        assertEquals(12.5, product.getPrice(), 0.001);
    }

    @Test
    void userStoresAndReturnsItsFields() {
        User user = new User();
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("test123");
        user.setRole("customer");

        assertEquals("Test User", user.getName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("test123", user.getPassword());
        assertEquals("customer", user.getRole());
    }

    @Test
    void orderItemStoresQuantityAndPrice() {
        OrderItem item = new OrderItem();
        item.setQuantity(3);
        item.setPrice(15.0);

        assertEquals(3, item.getQuantity());
        assertEquals(15.0, item.getPrice(), 0.001);
    }
}
