package io.ordermanagement.modules.customer.service.impl;

import io.ordermanagement.common.exceptions.BusinessException;
import io.ordermanagement.common.exceptions.ResourceNotFoundException;
import io.ordermanagement.modules.customer.entity.Customer;
import io.ordermanagement.modules.customer.repository.CustomerRepository;
import io.ordermanagement.modules.customer.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Override
    public Customer create(Customer customer) {
        if (existsByEmail(customer.getEmailAddress())) {
            throw new BusinessException("Customer with email address already exists: " + customer.getEmailAddress());
        }
        return customerRepository.save(customer);
    }
    
    @Override
    public Page<Customer> findAll(Pageable pageable) {
        return customerRepository.findAll(pageable);
    }
    
    @Override
    public Optional<Customer> findById(Long customerId) {
        return customerRepository.findById(customerId);
    }
    
    @Override
    public Customer findCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "customerId", customerId));
    }
    
    @Override
    public Customer update(Long customerId, Customer customerDetails) {
        Customer existingCustomer = findCustomerById(customerId);
        existingCustomer.setCustomerName(customerDetails.getCustomerName());
        existingCustomer.setEmailAddress(customerDetails.getEmailAddress());
        existingCustomer.setPhoneNumber(customerDetails.getPhoneNumber());
        return customerRepository.save(existingCustomer);
    }
    
    @Override
    public void deleteById(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer", "customerId", customerId);
        }
        customerRepository.deleteById(customerId);
    }
    
    @Override
    public Page<Customer> searchCustomersByName(String customerName, Pageable pageable) {
        return customerRepository.findByCustomerNameContainingIgnoreCase(customerName, pageable);
    }
    
    @Override
    public Customer addLoyaltyPoints(Long customerId, Integer points) {
        Customer existingCustomer = findCustomerById(customerId);
        existingCustomer.setLoyaltyPoints(existingCustomer.getLoyaltyPoints() + points);
        return customerRepository.save(existingCustomer);
    }
    
    @Override
    public Page<Customer> getCustomersByLoyaltyPoints(Integer minPoints, Pageable pageable) {
        return customerRepository.findByLoyaltyPointsGreaterThanEqual(minPoints, pageable);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return customerRepository.findByEmailAddress(email).isPresent();
    }
}