package com.example.demo.service;

import com.example.demo.model.Theater;
import com.example.demo.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheaterService {
    @Autowired
    private TheaterRepository repository;

    public List<Theater> getAll() { return repository.findAll(); }
    public Theater getById(Long id) { return repository.findById(id).orElse(null); }
    public Theater create(Theater t) { return repository.save(t); }
    public Theater update(Long id, Theater t) {
        t.setId(id); return repository.save(t);
    }
    public void delete(Long id) { repository.deleteById(id); }
}