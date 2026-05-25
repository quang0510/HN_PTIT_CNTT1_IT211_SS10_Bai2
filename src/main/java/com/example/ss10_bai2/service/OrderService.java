package com.example.ss10_bai2.service;


import com.example.ss10_bai2.dto.OrderRequest;
import com.example.ss10_bai2.entity.Order;
import com.example.ss10_bai2.entity.User;
import com.example.ss10_bai2.repository.OrderRepository;
import com.example.ss10_bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order create(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user id={}", request.getUserId());
                    return new RuntimeException("Không tìm thấy user");
                });

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus("PENDING");

        log.info("Tạo order thành công cho user id={}", user.getId());

        return orderRepository.save(order);
    }
}