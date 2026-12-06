package com.example.crud.service;

import com.example.crud.exception.CustomerNotFoundException;
import com.example.crud.model.Customer;
import com.example.crud.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business logic. The controller calls the service, the service calls the repository.
 */
@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public List<Customer> findByName(String name) {
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    public Customer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer create(Customer customer) {
        customer.setId(null); // the database generates the ID
        return repository.save(customer);
    }

    public Customer update(Long id, Customer data) {
        Customer existing = findById(id); // throws 404 if missing
        existing.setFirstName(data.getFirstName());
        existing.setLastName(data.getLastName());
        existing.setEmail(data.getEmail());
        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new CustomerNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}
