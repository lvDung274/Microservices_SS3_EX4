package com.example.order.models.mappers;

import com.example.order.models.dto.response.OrderResponseDTO;
import com.example.order.models.entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderResponseDTO toResponseDTO(Order order);
}
