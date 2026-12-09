package com.example.order.models.services;

import com.example.order.models.dto.req.OrderRequestDTO;
import com.example.order.models.dto.response.OrderResponseDTO;

public interface OrderService {

    OrderResponseDTO createOrder(OrderRequestDTO request);

    OrderResponseDTO getOrderById(Long id);
}
