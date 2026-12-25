package com.customer.application.repository;

import com.customer.domain.util.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.customer.domain.entities.Customer;

import java.util.List;
import java.util.Optional;

@Repository(value = "CustomerRepository")
public interface CustomerRepository extends JpaRepository<Customer, Long>{

    Optional<Customer> findCustomerById(Long id);
    Optional<Customer> findCustomerByUserName(String username);
    Optional<Customer> findCustomerByEmail(String email);
    Optional<List<Customer>> findCustomersByStatus(CustomerStatus status);

}
