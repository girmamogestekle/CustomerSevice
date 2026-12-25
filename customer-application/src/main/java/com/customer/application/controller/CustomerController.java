package com.customer.application.controller;

import com.customer.domain.request.CustomerPatchRequest;
import com.customer.domain.util.CustomerStatus;
import com.customer.application.service.CustomerService;
import com.customer.domain.entities.Customer;
import com.customer.domain.request.CustomerRequest;
import com.customer.domain.response.CustomerResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController(value = "CustomerController")
@RequiredArgsConstructor
@Slf4j
@RequestMapping(name = "CustomersAPIs",
        path = "/api/v1/customers",
        produces = MediaType.APPLICATION_JSON_VALUE)
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping(name = "CreateCustomer", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createCustomer(@Valid @RequestBody CustomerRequest customerRequest){
        log.info("Received request to create customer");
        Customer createdCustomer = customerService.createCustomer(customerRequest);
        log.info("Customer created with id={}", createdCustomer.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(mapCustomerEntityToCustomerResponse(createdCustomer));
    }

    @PutMapping(name = "UpdateCustomer", path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateCustomer(@PathVariable("id") Long id,
                                            @Valid @RequestBody CustomerRequest customerRequest) {
        log.info("Received request to update customer");
        Customer updatedCustomer = customerService.updateCustomer(id, customerRequest);
        log.info("Customer updated with id={}", updatedCustomer.getId());
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntityToCustomerResponse(updatedCustomer));
    }

    @PatchMapping(name = "PatchCustomer", path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> patchCustomer(@PathVariable("id") Long id,
                                            @Valid @RequestBody CustomerPatchRequest customerPatchRequest) {
        log.info("Received request to patch customer");
        Customer patchedCustomer = customerService.patchCustomer(id, customerPatchRequest);
        log.info("Customer patched with id={}", patchedCustomer.getId());
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntityToCustomerResponse(patchedCustomer));
    }

    @DeleteMapping(name = "DeleteCustomer", path = "/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable("id") Long id) {
        log.info("Received request to delete customer");
        customerService.deleteCustomer(id);
        log.info("Customer deleted with id={}", id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping(name = "GetCustomerById", path = "/id/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable("id") Long id) {
        log.info("Received request to get customer by id");
        Customer customer = customerService.findCustomerById(id);
        log.info("Get Customer By id={}", customer.getId());
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntityToCustomerResponse(customer));
    }

    @GetMapping(name = "GetCustomerByUsername", path = "/username/{username}")
    public ResponseEntity<?> getCustomerByUsername(@PathVariable("username") String username) {
        log.info("Received request to get customer by username");
        Customer customer = customerService.findCustomerByUserName(username);
        log.info("Get Customer By username={}", customer.getUserName());
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntityToCustomerResponse(customer));
    }

    @GetMapping(name = "GetCustomerByEmail", path = "/email/{email}")
    public ResponseEntity<?> getCustomerByEmail(@PathVariable("email") String email) {
        log.info("Received request to get customer by email");
        Customer customer = customerService.findCustomerByEmail(email);
        log.info("Get Customer By email={}", customer.getEmail());
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntityToCustomerResponse(customer));
    }

    @GetMapping(name = "GetCustomerByStatus", path = "/status/{status}")
    public ResponseEntity<?> getCustomerByStatus(@PathVariable("status") String status) {
        log.info("Received request to get customer by status");
        List<Customer> customers = customerService.findCustomersByStatus(CustomerStatus.valueOf(status));
        log.info("Get Customers By status={}", customers.get(0).getStatus().toString());
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntitiesToCustomerResponses(customers));
    }

    @GetMapping(name = "GetCustomers")
    public ResponseEntity<?> getCustomers() {
        log.info("Received request to get customers");
        List<Customer> customers = customerService.findCustomers();
        log.info("Get Customers");
        return ResponseEntity.status(HttpStatus.OK).body(mapCustomerEntitiesToCustomerResponses(customers));
    }

    private CustomerResponse mapCustomerEntityToCustomerResponse(Customer customer){
        return CustomerResponse.builder()
                .userName(customer.getUserName())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .build();
    }

    private List<CustomerResponse> mapCustomerEntitiesToCustomerResponses(List<Customer> customers){
        return customers.stream().map(this::mapCustomerEntityToCustomerResponse)
                .toList();
    }
}
