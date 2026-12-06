package com.example.crud.controller;

import com.example.crud.model.Customer;
import com.example.crud.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * REST endpoints for customers. All requests and responses use JSON.
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // GET /api/customers            -> all customers        (200 OK)
    // GET /api/customers?name=John  -> filtered by name     (200 OK)
    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return service.findByName(name);
        }
        return service.findAll();
    }

    // GET /api/customers/{id}  -> one customer (200 OK) or 404 Not Found
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // POST /api/customers  -> create (201 Created + Location header) or 400 Bad Request
    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody Customer customer) {
        Customer saved = service.create(customer);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // PUT /api/customers/{id}  -> update (200 OK), 400 Bad Request or 404 Not Found
    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @Valid @RequestBody Customer customer) {
        return service.update(id, customer);
    }

    // DELETE /api/customers/{id}  -> 204 No Content or 404 Not Found
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    // GET /api/customers/statistics
@GetMapping("/statistics")
public Map<String, Object> statistics() {
    Map<String, Object> stats = new LinkedHashMap<>();
    stats.put("totalCustomers", service.count());
    stats.put("contributorStudentId", "79835");
    return stats;
}
}
