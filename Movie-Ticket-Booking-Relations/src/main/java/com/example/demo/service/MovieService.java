
package com.example.demo.service;

import com.example.demo.model.Movie;
import com.example.demo.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository repo;
    public MovieService(MovieRepository repo) { this.repo = repo; }

    public Movie create(Movie m) { return repo.save(m); }
    public List<Movie> getAll() { return repo.findAll(); }
    public Optional<Movie> getById(Long id) { return repo.findById(id); }
    public Movie update(Long id, Movie updated) {
        updated.setId(id);
        return repo.save(updated);
    }
    public void delete(Long id) { repo.deleteById(id); }
}