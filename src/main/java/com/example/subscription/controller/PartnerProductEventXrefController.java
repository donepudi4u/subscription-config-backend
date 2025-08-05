package com.example.subscription.controller;

import com.example.subscription.entity.PartnerProductEventXref;
import com.example.subscription.service.PartnerProductEventXrefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/partnerProductEventXrefs")
public class PartnerProductEventXrefController {
    @Autowired
    private PartnerProductEventXrefService service;

    @GetMapping
    public List<PartnerProductEventXref> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Optional<PartnerProductEventXref> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public PartnerProductEventXref create(@RequestBody PartnerProductEventXref item) {
        return service.create(item);
    }

    @PutMapping("/{id}")
    public PartnerProductEventXref update(@PathVariable Long id, @RequestBody PartnerProductEventXref item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}