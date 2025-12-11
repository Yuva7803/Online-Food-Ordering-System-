package com.example.Ofos.controller;

import com.example.Ofos.entity.MenuItem;
import com.example.Ofos.service.MenuItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/menuitems")
public class MenuItemController {

    private final MenuItemService service;

    public MenuItemController(MenuItemService service) {
        this.service = service;
    }

    // Get all menu items
    @GetMapping
    public List<MenuItem> all() {
        return service.findAll();
    }

    // Get menu item by ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new menu item
    @PostMapping("/add")
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem item) {
        MenuItem saved = service.save(item);
        return ResponseEntity.created(URI.create("/api/menuitems/" + saved.getId()))
                .body(saved);
    }

    // Update existing menu item
    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> update(@PathVariable Long id, @RequestBody MenuItem item) {
        return service.findById(id).map(existing -> {

            existing.setName(item.getName());
            existing.setDescription(item.getDescription());
            existing.setPrice(item.getPrice());
            existing.setRestaurant(item.getRestaurant());

            MenuItem updated = service.save(existing);
            return ResponseEntity.ok(updated);

        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (service.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteById(id);     
        return ResponseEntity.noContent().build();
    }
}
