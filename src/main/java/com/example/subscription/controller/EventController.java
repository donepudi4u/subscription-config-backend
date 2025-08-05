package com.example.subscription.controller;

import com.example.subscription.entity.Event;
import com.example.subscription.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
public class EventController {
    @Autowired
    private EventService service;

    @GetMapping
    public List<Event> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Event> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Event create(@RequestBody Event item) {
        return service.create(item);
    }

    @PutMapping("/{id}")
    public Event update(@PathVariable Long id, @RequestBody Event item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}