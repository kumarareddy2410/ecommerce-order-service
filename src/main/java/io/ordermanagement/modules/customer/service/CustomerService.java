package io.ordermanagement.modules.customer.service;

import io.ordermanagement.common.base.BaseService;
import io.ordermanagement.modules.customer.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService extends BaseService<Customer, Long> {
    
    Customer findCustomerById(Long customerId);
    
    Page<Customer> searchCustomersByName(String customerName, Pageable pageable);
    
    Customer addLoyaltyPoints(Long customerId, Integer points);
    
    Page<Customer> getCustomersByLoyaltyPoints(Integer minPoints, Pageable pageable);
    
    boolean existsByEmail(String email);
}