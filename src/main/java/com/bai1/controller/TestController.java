package com.bai1.controller;

import com.bai1.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping()
    public String test() {
        transactionService.processPayment("123", 1000);
        return "Thanh toán thành công";
    }
}
