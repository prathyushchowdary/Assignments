

package com.example.demo.controller;

import com.example.demo.model.Theater;
import com.example.demo.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {
    @Autowired
    private TheaterService service;

    @GetMapping 
    public List<Theater> getAll() { 
    	return service.getAll(); 
    	}
    @GetMapping("/{id}") 
    public Theater get(@PathVariable Long id) { 
    	return service.getById(id); 
    	}
    @PostMapping public Theater create(@RequestBody Theater t) { 
    	return service.create(t); 
    	}
    @PutMapping("/{id}") public Theater update(@PathVariable Long id, @RequestBody Theater t) {
        return service.update(id, t);
    }
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Long id) { 
    	service.delete(id); 
    	}
}