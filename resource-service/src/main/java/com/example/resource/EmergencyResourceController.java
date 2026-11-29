package com.example.resource;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/resources")
public class EmergencyResourceController {
    private final EmergencyResourceRepository repository;

    public EmergencyResourceController(EmergencyResourceRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<EmergencyResource> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public EmergencyResource findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));
    }

    @PostMapping
    public EmergencyResource create(@RequestBody EmergencyResource entity) {
        return repository.save(entity);
    }

    @PutMapping("/{id}")
    public EmergencyResource update(@PathVariable Long id, @RequestBody EmergencyResource request) {
        EmergencyResource entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));
        entity.setName(request.getName());
        entity.setCategory(request.getCategory());
        entity.setLocation(request.getLocation());
        entity.setQuantity(request.getQuantity());
        entity.setStatus(request.getStatus());
        return repository.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }
        repository.deleteById(id);
    }
}
