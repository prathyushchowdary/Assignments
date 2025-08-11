
package com.example.demo.service;

import com.example.demo.model.Theater;
import com.example.demo.repository.TheaterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TheaterService {
    private final TheaterRepository repo;
    public TheaterService(TheaterRepository repo) { this.repo = repo; }

    public Theater create(Theater t) { return repo.save(t); }
    public List<Theater> getAll() { return repo.findAll(); }
    public Optional<Theater> getById(Long id) { return repo.findById(id); }
    public Theater update(Long id, Theater updated) {
        updated.setId(id);
        return repo.save(updated);
    }
    public void delete(Long id) { repo.deleteById(id); }
}