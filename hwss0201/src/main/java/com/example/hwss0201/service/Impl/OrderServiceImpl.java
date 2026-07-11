package com.example.hwss0201.service.Impl;

import com.example.hwss0201.repository.OrderRepository;
import com.example.hwss0201.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public String healthCheck() {
        return "Order Service is Up";
    }
}
