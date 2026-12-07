package com.firs.project.controller;

import com.firs.project.model.Order;
import com.firs.project.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Test
    void createOrderReturnsCreatedOrder() throws Exception {
        Order order = new Order();
        order.setStatus("Processing");
        order.setTotalAmount(45.0);
        when(orderService.createOrder(eq("customer@test.com"), anyList())).thenReturn(order);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userEmail\":\"customer@test.com\",\"items\":[{\"name\":\"Sample Product\",\"qty\":2}]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Processing"))
                .andExpect(jsonPath("$.totalAmount").value(45.0));
    }

    @Test
    void createOrderReturnsBadRequestWhenServiceRejectsOrder() throws Exception {
        when(orderService.createOrder(eq("missing@test.com"), anyList()))
                .thenThrow(new RuntimeException("User not found"));

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userEmail\":\"missing@test.com\",\"items\":[]}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getOrdersReturnsOrderList() throws Exception {
        Order order = new Order();
        order.setStatus("Processing");
        order.setTotalAmount(25.0);
        when(orderService.getAllOrders()).thenReturn(List.of(order));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("Processing"));
    }
}
