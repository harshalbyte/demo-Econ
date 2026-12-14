package com.harshal.demoEcom.controller;
import com.harshal.demoEcom.dto.OrderItemRequest;
import com.harshal.demoEcom.model.Order;
import com.harshal.demoEcom.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Buy 1 or multiple products in a single request
    @PostMapping
    public Order placeOrder(Principal principal, @Valid @RequestBody List<OrderItemRequest> items) {
        return orderService.placeOrder(principal.getName(), items);
    }

    // View logged-in user's order history
    @GetMapping("/my")
    public List<Order> getMyOrders(Principal principal) {
        return orderService.getMyOrders(principal.getName());
    }
}
