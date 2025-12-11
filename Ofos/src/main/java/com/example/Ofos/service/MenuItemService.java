package com.example.Ofos.service;

import com.example.Ofos.entity.MenuItem;
import com.example.Ofos.entity.Restaurant;
import com.example.Ofos.repository.MenuItemRepository;
import com.example.Ofos.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepo;
    private final RestaurantRepository restaurantRepo;

    public MenuItemService(MenuItemRepository menuItemRepo, RestaurantRepository restaurantRepo) {
        this.menuItemRepo = menuItemRepo;
        this.restaurantRepo = restaurantRepo;
    }

    // Create or update menu item
    public MenuItem save(MenuItem item) {
        return menuItemRepo.save(item);
    }

    // Get all menu items
    public List<MenuItem> findAll() {
        return menuItemRepo.findAll();
    }

    // Get specific menu item by ID
    public Optional<MenuItem> findById(Long id) {
        return menuItemRepo.findById(id);
    }

    // Get menu items by restaurant ID
    public List<MenuItem> findByRestaurantId(Long restaurantId) {
        return menuItemRepo.findByRestaurantId(restaurantId);
    }

    // Delete by ID
    public void deleteById(Long id) {
        menuItemRepo.deleteById(id);
    }

    // Assign a menu item to a restaurant
    public Optional<MenuItem> assignToRestaurant(Long menuItemId, Long restaurantId) {
        Optional<MenuItem> itemOpt = menuItemRepo.findById(menuItemId);
        Optional<Restaurant> restOpt = restaurantRepo.findById(restaurantId);

        if (itemOpt.isPresent() && restOpt.isPresent()) {
            MenuItem item = itemOpt.get();
            item.setRestaurant(restOpt.get());
            return Optional.of(menuItemRepo.save(item));
        }
        return Optional.empty();
    }
}
