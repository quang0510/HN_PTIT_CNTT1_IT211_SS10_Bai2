package com.example.ss10_bai2.service;

import com.example.ss10_bai2.dto.PaymentRequest;
import com.example.ss10_bai2.entity.Order;
import com.example.ss10_bai2.entity.UserAccount;
import com.example.ss10_bai2.repository.OrderRepository;
import com.example.ss10_bai2.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public String pay(PaymentRequest request) {

        try {
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy order id={}", request.getOrderId());
                        return new RuntimeException("Không tìm thấy order");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn("User {} không sở hữu order {}", request.getUserId(), request.getOrderId());

                return "Order không thuộc user";
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn("Order {} đã thanh toán", request.getOrderId());

                return "Order already paid";
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy account của user {}", request.getUserId());

                        return new RuntimeException("Account not found");
                    });

            if (account.getBalance() < request.getAmount()) {

                log.warn("User {} không đủ tiền", request.getUserId());

                return "Không đủ tiền";
            }

            account.setBalance(
                    account.getBalance() - request.getAmount());

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info("Thanh toán thành công order {} bởi user {}", order.getId(), request.getUserId());

            return "Thanh toán thành công";

        } catch (Exception e) {
            log.error("Lỗi hệ thống khi thanh toán", e);
            throw e;
        }
    }
}