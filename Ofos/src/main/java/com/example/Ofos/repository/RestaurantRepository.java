package com.example.Ofos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Ofos.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
