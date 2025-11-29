package io.ordermanagement.modules.customer.repository;

import io.ordermanagement.modules.customer.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    Page<Customer> findByCustomerNameContainingIgnoreCase(String customerName, Pageable pageable);
    
    Optional<Customer> findByEmailAddress(String emailAddress);
    
    @Query("SELECT c FROM Customer c WHERE c.loyaltyPoints >= :minPoints")
    Page<Customer> findByLoyaltyPointsGreaterThanEqual(@Param("minPoints") Integer minPoints, Pageable pageable);
}