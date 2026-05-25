package com.example.ss10_bai2.service;

import com.example.ss10_bai2.dto.AccountRequest;
import com.example.ss10_bai2.entity.User;
import com.example.ss10_bai2.entity.UserAccount;
import com.example.ss10_bai2.repository.UserAccountRepository;
import com.example.ss10_bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount create(AccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {log.warn("Không tìm thấy user id={}", request.getUserId());
                    return new RuntimeException("Không tìm thấy user");
                });

        UserAccount account = new UserAccount();
        account.setUser(user);
        account.setBalance(request.getBalance());

        log.info("Tạo account thành công cho user id={}", user.getId());

        return accountRepository.save(account);
    }
}