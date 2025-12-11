package com.example.Ofos.controller;


import com.example.Ofos.entity.Restaurant;
import com.example.Ofos.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
private final RestaurantService service;


public RestaurantController(RestaurantService service) {
this.service = service;
}


@GetMapping
public List<Restaurant> all() { return service.findAll(); }


@GetMapping("/{id}")
public ResponseEntity<Restaurant> get(@PathVariable Long id) {
return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
}


@PostMapping("/add")
public ResponseEntity<Restaurant> create(@RequestBody Restaurant r) {
Restaurant saved = service.save(r);
return ResponseEntity.created(URI.create("/api/restaurants/" + saved.getId())).body(saved);
}


@PutMapping("/{id}")
public ResponseEntity<Restaurant> update(@PathVariable Long id, @RequestBody Restaurant r) {
    return service.findById(id).map(existing -> {

        existing.setName(r.getName());
        existing.setAddress(r.getAddress());
        existing.setPhone(r.getPhone());

        Restaurant updated = service.save(existing);
        return ResponseEntity.ok(updated);

    }).orElse(ResponseEntity.notFound().build());
}


public RestaurantService getService() {
	return service;
}
}
