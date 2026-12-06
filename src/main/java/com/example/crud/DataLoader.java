package com.example.crud;

import com.example.crud.model.Customer;
import com.example.crud.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Adds a few sample customers the first time the application starts (only if the table is empty).
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository repository;

    public DataLoader(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Customer("John", "Smith", "john.smith@example.com"));
            repository.save(new Customer("Anna", "Kowalska", "anna.kowalska@example.com"));
            repository.save(new Customer("Johnny", "Walker", "johnny.walker@example.com"));
        }
    }
}
