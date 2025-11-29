package io.ordermanagement.modules.customer.controller;

import io.ordermanagement.common.constants.ApiConstants;
import io.ordermanagement.modules.customer.entity.Customer;
import io.ordermanagement.modules.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiConstants.CUSTOMERS_PATH)
@CrossOrigin(origins = "*")
public class CustomerController {
    
    @Autowired
    private CustomerService customerService;
    
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
        Customer createdCustomer = customerService.create(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
    }
    
    @GetMapping
    public ResponseEntity<Page<Customer>> getAllCustomers(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Customer> customersPage = customerService.findAll(pageable);
        return ResponseEntity.ok(customersPage);
    }
    
    @GetMapping("/{customerId}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long customerId) {
        return customerService.findById(customerId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{customerId}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long customerId, 
            @Valid @RequestBody Customer customerDetails) {
        Customer updatedCustomer = customerService.update(customerId, customerDetails);
        return ResponseEntity.ok(updatedCustomer);
    }
    
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long customerId) {
        customerService.deleteById(customerId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<Page<Customer>> searchCustomers(
            @RequestParam String customerName,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Customer> customersPage = customerService.searchCustomersByName(customerName, pageable);
        return ResponseEntity.ok(customersPage);
    }
    
    @PatchMapping("/{customerId}/loyalty-points")
    public ResponseEntity<Customer> addLoyaltyPoints(
            @PathVariable Long customerId, 
            @RequestParam Integer loyaltyPoints) {
        Customer updatedCustomer = customerService.addLoyaltyPoints(customerId, loyaltyPoints);
        return ResponseEntity.ok(updatedCustomer);
    }
}