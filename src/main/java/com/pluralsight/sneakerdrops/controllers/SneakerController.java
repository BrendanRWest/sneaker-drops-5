package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Receives every request that starts with /sneakers and decides the answer.
// The service does the work; the controller chooses the status.
@RestController
@RequestMapping("/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    // GET /sneakers: every sneaker, read from MySQL.
    @GetMapping
    public List<Sneaker> getAll() {
        return sneakerService.getAll();
    }

    // GET /sneakers/{id}: one sneaker.
    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {
        // An id of zero or less can never exist: the client sent a wrong request, so 400 and not 404.
        if (id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The id must be 1 or more, not " + id);
        }

        Sneaker sneaker = sneakerService.getById(id);
        if (sneaker == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }
        return sneaker;
    }

    @PostMapping
    public ResponseEntity<Sneaker> create(@RequestBody Sneaker sneaker) {
        Sneaker saved = sneakerService.create(sneaker);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable int id, @RequestBody Sneaker sneaker) {
        Sneaker updated = sneakerService.update(id, sneaker);

        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return updated;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean deleted = sneakerService.delete(id);

        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return ResponseEntity.noContent().build();
    }
}