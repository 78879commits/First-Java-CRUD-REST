package com.example.crud.repository;

import com.example.crud.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA writes the SQL for us.
 * JpaRepository already gives: findAll, findById, save, deleteById, existsById, count, ...
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Spring builds this query from the method name:
    // WHERE lower(first_name) LIKE %name% OR lower(last_name) LIKE %name%
    List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName,
                                                                                    String lastName);
}
