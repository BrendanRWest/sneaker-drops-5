package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Holds the work on sneakers, so the controller only deals with requests and answers.
// The sneakers now come from MySQL, through the repository Spring hands over.
@Service
public class SneakerService {

    private final SneakerRepository sneakerRepository;

    public SneakerService(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }

    // Every row of the sneakers table. In the console: Hibernate: select ... from sneakers s1_0
    public List<Sneaker> getAll() {
        return sneakerRepository.findAll();
    }

    // One sneaker, or null when no row has this id.
    // findById gives an Optional (a box that may be empty); orElse(null) opens it.
    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);
    }

    public Sneaker create(Sneaker sneaker) {
        // save inserts when the id is 0 and updates when the id exists. Setting the id
        // to 0 makes sure a POST always creates a new row, whatever id the body carried.
        sneaker.setSneakerId(0);
        return sneakerRepository.save(sneaker);
    }

    public Sneaker update(int id, Sneaker sneaker) {
        Sneaker existing = sneakerRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        // PUT replaces the whole game, so every field is copied, not only the changed ones.
        existing.setSneakerId(sneaker.getSneakerId());
        existing.setBrand(sneaker.getBrand());
        existing.setModel(sneaker.getModel());
        existing.setPrice(sneaker.getPrice());
        existing.setReleaseYear(sneaker.getReleaseYear());
        existing.setLimitedEdition(sneaker.isLimitedEdition());

        // existing carries its id, so save runs an UPDATE on that row.
        return sneakerRepository.save(existing);
    }

    public boolean delete(int id) {
        if (!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);
        return true;
    }
}