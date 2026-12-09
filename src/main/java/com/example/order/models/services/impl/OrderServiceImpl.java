package com.example.order.models.services.impl;

import com.example.order.exceptions.ResourceNotFoundException;
import com.example.order.models.dto.req.OrderRequestDTO;
import com.example.order.models.dto.response.OrderResponseDTO;
import com.example.order.models.entities.Order;
import com.example.order.models.mappers.OrderMapper;
import com.example.order.models.repositories.OrderRepository;
import com.example.order.models.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;


    @Override
    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        BigDecimal unitPrice = mockProductPrice(request.productId());
        BigDecimal totalAmount = unitPrice.multiply(BigDecimal.valueOf(request.quantity()));

        Order order = Order.builder()
                .customerId(request.customerId())
                .productId(request.productId())
                .orderDate(LocalDateTime.now())
                .totalAmount(totalAmount)
                .build();

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toResponseDTO(savedOrder);
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return orderMapper.toResponseDTO(order);
    }

    // Giả lập đơn giá lấy từ Product Service
    private BigDecimal mockProductPrice(Long productId) {
        return BigDecimal.valueOf(100_000L);
    }
}
