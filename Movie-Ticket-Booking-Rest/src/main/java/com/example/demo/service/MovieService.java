package com.example.demo.service;
import com.example.demo.model.Movie;
import com.example.demo.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository repository;

    public List<Movie> getAll() { return repository.findAll(); }
    public Movie getById(Long id) { return repository.findById(id).orElse(null); }
    public Movie create(Movie m) { return repository.save(m); }
    public Movie update(Long id, Movie m) {
        m.setId(id); return repository.save(m);
    }
    public void delete(Long id) { repository.deleteById(id); }
   }