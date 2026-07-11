package com.example.hwss0201.controller;

import com.example.hwss0201.dto.response.ApiResponse;
import com.example.hwss0201.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    @GetMapping("/health-check")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Thành công!",
                orderService.healthCheck(),
                null,
                LocalDateTime.now()
        ), HttpStatus.OK);
    }
}
