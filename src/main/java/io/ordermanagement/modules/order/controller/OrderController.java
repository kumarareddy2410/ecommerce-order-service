package io.ordermanagement.modules.order.controller;

import io.ordermanagement.common.constants.ApiConstants;
import io.ordermanagement.common.enums.OrderStatus;
import io.ordermanagement.modules.order.dto.OrderRequestDto;
import io.ordermanagement.modules.order.dto.OrderResponseDto;
import io.ordermanagement.modules.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiConstants.ORDERS_PATH)
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@Valid @RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto createdOrder = orderService.createOrder(orderRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }
    
    @GetMapping
    public ResponseEntity<Page<OrderResponseDto>> getAllOrders(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = ApiConstants.DEFAULT_SORT_FIELD) String sortBy,
            @RequestParam(defaultValue = ApiConstants.DEFAULT_SORT_DIRECTION) String sortDirection) {
        
        Sort sortOrder = sortDirection.equalsIgnoreCase("desc") ? 
                        Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortOrder);
        
        Page<OrderResponseDto> ordersPage = orderService.getAllOrdersDto(pageable);
        return ResponseEntity.ok(ordersPage);
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderDtoById(orderId) != null ? 
                ResponseEntity.ok(orderService.getOrderDtoById(orderId)) :
                ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{orderId}")
    public ResponseEntity<OrderResponseDto> updateOrder(
            @PathVariable Long orderId, 
            @Valid @RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto updatedOrder = orderService.updateOrder(orderId, orderRequestDto);
        return ResponseEntity.ok(updatedOrder);
    }
    
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId) {
        orderService.deleteById(orderId);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{orderId}/status")
    public ResponseEntity<OrderResponseDto> updateOrderStatus(
            @PathVariable Long orderId, 
            @RequestParam OrderStatus orderStatus) {
        OrderResponseDto updatedOrder = orderService.updateOrderStatus(orderId, orderStatus);
        return ResponseEntity.ok(updatedOrder);
    }
    
    @GetMapping("/status/{orderStatus}")
    public ResponseEntity<Page<OrderResponseDto>> getOrdersByStatus(
            @PathVariable OrderStatus orderStatus,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<OrderResponseDto> ordersPage = orderService.getOrdersByStatus(orderStatus, pageable);
        return ResponseEntity.ok(ordersPage);
    }
}