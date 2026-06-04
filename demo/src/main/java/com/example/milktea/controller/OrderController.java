package com.example.milktea.controller;

import com.example.milktea.dto.*;
import com.example.milktea.entity.Order;
import com.example.milktea.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    // CUSTOMER
    @PostMapping
    public Order createOrder(
            @RequestBody OrderRequest request,
            Authentication authentication
    ) {

        return service.createOrder(
                request,
                authentication);
    }

    // CUSTOMER
    @GetMapping("/my")
    public List<Order> getMyOrders(
            Authentication authentication
    ) {

        return service.getMyOrders(
                authentication);
    }

    // STAFF + ADMIN
    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    // STAFF
    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request
    ) {

        return service.updateStatus(
                id,
                request.getStatus());
    }
}