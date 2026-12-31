package com.customer.application.service;

import com.customer.application.exception.CustomerException;
import com.customer.application.repository.CustomerRepository;
import com.customer.domain.entities.Customer;
import com.customer.domain.request.CustomerPatchRequest;
import com.customer.domain.request.CustomerRequest;
import com.customer.domain.util.KafkaMessage;
import com.customer.domain.util.CustomerStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service(value = "CustomerService")
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final KafkaTemplate<String, KafkaMessage> kafkaTemplate;

    public Customer createCustomer(CustomerRequest customerRequest){
        log.info("Creating customer with username={}", customerRequest.getUserName());
        Customer customer = mapCustomerRequestToCustomerEntity(customerRequest);
        customer.setStatus(CustomerStatus.CREATED);
        customer.setCreateDate(new Date());
        log.debug("Mapped customer request to Customer entity, status={}", customer.getStatus());
        Customer createdCustomer = customerRepository.save(customer);
        log.info("Customer created successfully with id={}", createdCustomer.getId());
        kafkaPublish(new KafkaMessage(
                "Customer: " + createdCustomer.getFirstName() + createdCustomer.getLastName() + " created successfully! ",
                createdCustomer.getId(),
                createdCustomer.getUserName(),
                createdCustomer.getEmail(),
                createdCustomer.getStatus().toString(),
                LocalDateTime.now()
        ));
        log.info("Customer Kafka message published successfully for created new customer with id={}", createdCustomer.getId());
        return createdCustomer;
    }

    @Transactional
    public Customer updateCustomer(Long id, CustomerRequest customerRequest){
        log.info("Updating customer with id={}", id);
        Customer customer = findCustomerById(id);
        customer.setUserName(customerRequest.getUserName());
        customer.setFirstName(customerRequest.getFirstName());
        customer.setLastName(customerRequest.getLastName());
        customer.setEmail(customerRequest.getEmail());
        customer.setLastModifiedDate(new Date());
        log.debug("Mapped customer request to Customer entity and updated Customer Entity, customer={}", customer);
        Customer updatedCustomer = customerRepository.save(customer);
        log.info("Customer updated successfully with id={}", updatedCustomer.getId());
        kafkaPublish(new KafkaMessage(
                "Customer: " + updatedCustomer.getFirstName() + updatedCustomer.getLastName() + " updated successfully! ",
                updatedCustomer.getId(),
                updatedCustomer.getUserName(),
                updatedCustomer.getEmail(),
                updatedCustomer.getStatus().toString(),
                LocalDateTime.now()
        ));
        log.info("Customer Kafka message published successfully for updated customer with id={}", updatedCustomer.getId());
        return updatedCustomer;
    }

    @Transactional
    public Customer patchCustomer(Long id, CustomerPatchRequest customerPatchRequest){
        log.info("Patching customer with id={}", id);
        Customer customer = findCustomerById(id);
        if(customerPatchRequest.getUserName() != null || !customerPatchRequest.getUserName().isBlank()) customer.setUserName(customerPatchRequest.getUserName());
        if(customerPatchRequest.getFirstName() != null || !customerPatchRequest.getFirstName().isBlank()) customer.setFirstName(customerPatchRequest.getFirstName());
        if(customerPatchRequest.getLastName() != null || !customerPatchRequest.getLastName().isBlank()) customer.setLastName(customerPatchRequest.getLastName());
        if(customerPatchRequest.getEmail() != null || !customerPatchRequest.getEmail().isBlank()) customer.setEmail(customerPatchRequest.getEmail());
        customer.setLastModifiedDate(new Date());
        log.debug("Mapped customer patch request to Customer entity and patched Customer Entity, customer={}", customer);
        Customer patchedCustomer = customerRepository.save(customer);
        log.info("Customer patched successfully with id={}", patchedCustomer.getId());
        kafkaPublish(new KafkaMessage(
                "Customer: " + patchedCustomer.getFirstName() + patchedCustomer.getLastName() + " patched successfully! ",
                patchedCustomer.getId(),
                patchedCustomer.getUserName(),
                patchedCustomer.getEmail(),
                patchedCustomer.getStatus().toString(),
                LocalDateTime.now()
        ));
        log.info("Customer Kafka message published successfully for patched customer with id={}", patchedCustomer.getId());
        return patchedCustomer;
    }

    @Transactional
    public void deleteCustomer(Long id) {
        log.info("Deleting customer with id={}", id);
        Customer customer = findCustomerById(id);
        customerRepository.delete(customer);
        log.info("Customer deleted with id={}", id);
        kafkaPublish(new KafkaMessage(
                "Customer: " + customer.getFirstName() + customer.getLastName() + " deleted successfully! ",
                customer.getId(),
                customer.getUserName(),
                customer.getEmail(),
                customer.getStatus().toString(),
                LocalDateTime.now()
        ));
        log.info("Customer Kafka message published successfully for deleted customer with id={}", customer.getId());
    }

    public Customer findCustomerById(Long id) {
        log.info("Getting customer by id={}", id);
        return customerRepository.findCustomerById(id)
                .orElseThrow(() -> CustomerException.customerNotFoundExceptionById(id));
    }

    public Customer findCustomerByUserName(String username){
        log.info("Getting customer by username={}", username);
        return customerRepository.findCustomerByUserName(username)
                .orElseThrow(() -> CustomerException.customerNotFoundExceptionByUserName(username));
    }

    public Customer findCustomerByEmail(String email){
        log.info("Getting customer by email={}", email);
        return customerRepository.findCustomerByEmail(email)
                .orElseThrow(() -> CustomerException.customerNotFoundExceptionByEmail(email));

    }

    public List<Customer> findCustomersByStatus(CustomerStatus customerStatus){
        log.info("Getting customers by status={}", customerStatus);
        return customerRepository.findCustomersByStatus(customerStatus)
                .orElseThrow(() -> CustomerException.customerNotFoundExceptionByStatus(customerStatus.toString()));
    }

    public List<Customer> findCustomers(){
        log.info("Getting customers");
        return customerRepository.findAll();
    }

    private Customer mapCustomerRequestToCustomerEntity(CustomerRequest customerRequest){
        log.debug("Mapping CustomerRequest to Customer entity");
        Customer customer =  new Customer();
        customer.setUserName(customerRequest.getUserName());
        customer.setFirstName(customerRequest.getFirstName());
        customer.setLastName(customerRequest.getLastName());
        customer.setEmail(customerRequest.getEmail());
        return customer;
    }

    private void kafkaPublish(KafkaMessage kafkaMessage){
        kafkaTemplate.send("notification", kafkaMessage);
    }
}
