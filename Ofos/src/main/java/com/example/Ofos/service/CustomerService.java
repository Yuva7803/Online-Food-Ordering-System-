package com.example.Ofos.service;

import com.example.Ofos.entity.Customer;
import com.example.Ofos.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> findAll() {
        return repo.findAll();
    }

    public Optional<Customer> findById(Long id) {
        return repo.findById(id);
    }

    public Customer save(Customer customer) {
        return repo.save(customer);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
