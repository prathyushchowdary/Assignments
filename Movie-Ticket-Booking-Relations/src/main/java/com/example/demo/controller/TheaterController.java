
package com.example.demo.controller;

import com.example.demo.model.Theater;
import com.example.demo.service.TheaterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {
    private final TheaterService service;
    public TheaterController(TheaterService service) { this.service = service; }

    @GetMapping
    public List<Theater> all() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Theater> get(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Theater create(@RequestBody Theater t) { return service.create(t); }

    @PutMapping("/{id}")
    public Theater update(@PathVariable Long id, @RequestBody Theater t) { return service.update(id, t); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}