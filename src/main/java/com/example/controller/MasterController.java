package com.example.controller;

import com.example.model.Master;
import com.example.repository.MasterRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/masters")
public class MasterController 
{
    private final MasterRepository repository;

    public MasterController(MasterRepository repository)
    {
        this.repository = repository;
    }

    @GetMapping(produces = {"application/json", "application/xml"})
    public Page<Master> getAll(@RequestParam Optional<String> name, Pageable pageable)
    {
        return name.isPresent() ? repository.findByNameContaining(name.get(), pageable) : repository.findAll(pageable);
    }

    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<Master> getById(@PathVariable Long id)
    {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public ResponseEntity<Master> create(@Valid @RequestBody Master master, UriComponentsBuilder uriBuilder)
    {
        Master saved = repository.save(master);
        URI location = uriBuilder.path("/api/masters/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping(value = "/{id}", consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public ResponseEntity<Master> update(@PathVariable Long id, @Valid @RequestBody Master details)
    {
        return repository.findById(id).map(master ->
        {
            master.setName(details.getName());
            master.setBirthYear(details.getBirthYear());
            return ResponseEntity.ok(repository.save(master));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id)
    {
        return repository.findById(id).map(master ->
        {
            repository.delete(master);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
