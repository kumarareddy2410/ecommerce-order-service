package io.ordermanagement.modules.order.mapper;

import io.ordermanagement.modules.order.dto.OrderRequestDto;
import io.ordermanagement.modules.order.dto.OrderResponseDto;
import io.ordermanagement.modules.order.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
    
    public Order toEntity(OrderRequestDto requestDto) {
        if (requestDto == null) return null;
        
        Order order = new Order();
        order.setProductName(requestDto.getProductName());
        order.setOrderQuantity(requestDto.getOrderQuantity());
        order.setUnitPrice(requestDto.getUnitPrice());
        return order;
    }
    
    public OrderResponseDto toResponseDto(Order order) {
        if (order == null) return null;
        
        OrderResponseDto responseDto = new OrderResponseDto();
        responseDto.setOrderId(order.getOrderId());
        responseDto.setProductName(order.getProductName());
        responseDto.setOrderQuantity(order.getOrderQuantity());
        responseDto.setUnitPrice(order.getUnitPrice());
        responseDto.setOrderStatus(order.getOrderStatus());
        responseDto.setTotalAmount(order.getTotalAmount());
        responseDto.setOrderDate(order.getOrderDate());
        responseDto.setCustomerName(order.getCustomer() != null ? order.getCustomer().getCustomerName() : null);
        responseDto.setProductDetails(order.getProduct() != null ? order.getProduct().getProductName() : null);
        return responseDto;
    }
    
    public void updateEntityFromDto(OrderRequestDto requestDto, Order order) {
        if (requestDto == null || order == null) return;
        
        order.setProductName(requestDto.getProductName());
        order.setOrderQuantity(requestDto.getOrderQuantity());
        order.setUnitPrice(requestDto.getUnitPrice());
    }
}