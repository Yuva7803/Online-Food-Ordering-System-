package com.example.Ofos.service;

import org.springframework.stereotype.Service;
import com.example.Ofos.entity.Restaurant;
import com.example.Ofos.repository.RestaurantRepository;
import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository repo;

    public RestaurantService(RestaurantRepository repo) {
        this.repo = repo;
    }

    public Restaurant save(Restaurant r) { return repo.save(r); }
    public List<Restaurant> findAll(){ return repo.findAll(); }
    public java.util.Optional<Restaurant> findById(Long id){ return repo.findById(id); }
    public void delete(Long id){ repo.deleteById(id); }
}
