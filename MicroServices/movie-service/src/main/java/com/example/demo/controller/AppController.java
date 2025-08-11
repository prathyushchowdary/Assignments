
package com.example.demo.controller;

import com.example.demo.model.Movie;
import com.example.demo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class AppController {
    @Autowired
    private MovieService service;

    @GetMapping 
    public List<Movie> getAll() 
    { 
    	return service.getAll(); 
    }
    @GetMapping("/{id}") 
    public Movie get(@PathVariable Long id) 
    { 
    	return service.getById(id); 
    }
    @PostMapping 
    public Movie create(@RequestBody Movie m) 
    { 
    	return service.create(m); 
    }
    @PutMapping("/{id}") 
    public Movie update(@PathVariable Long id, @RequestBody Movie m) {
    return service.update(id, m);
    }
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Long id) { service.delete(id); }
}