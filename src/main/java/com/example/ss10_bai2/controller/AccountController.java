package com.example.ss10_bai2.controller;

import com.example.ss10_bai2.dto.AccountRequest;
import com.example.ss10_bai2.entity.UserAccount;
import com.example.ss10_bai2.service.AccountService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<UserAccount> create(@RequestBody AccountRequest request) {
        return ResponseEntity.ok(accountService.create(request));
    }

}