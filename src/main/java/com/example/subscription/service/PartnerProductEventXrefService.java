package com.example.subscription.service;

import com.example.subscription.entity.PartnerProductEventXref;
import com.example.subscription.repository.PartnerProductEventXrefRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PartnerProductEventXrefService {
    @Autowired
    private PartnerProductEventXrefRepository repository;

    public List<PartnerProductEventXref> getAll() {
        return repository.findAll();
    }

    public Optional<PartnerProductEventXref> getById(Long id) {
        return repository.findById(id);
    }

    public PartnerProductEventXref create(PartnerProductEventXref item) {
        return repository.save(item);
    }

    public PartnerProductEventXref update(Long id, PartnerProductEventXref item) {
        item.setId(id);
        return repository.save(item);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}