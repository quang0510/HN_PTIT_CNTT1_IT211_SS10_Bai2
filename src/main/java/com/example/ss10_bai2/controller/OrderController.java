package com.example.ss10_bai2.controller;

import com.example.ss10_bai2.dto.OrderRequest;
import com.example.ss10_bai2.entity.Order;
import com.example.ss10_bai2.service.OrderService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody OrderRequest request) {
        return ResponseEntity.ok(orderService.create(request));
    }
}
