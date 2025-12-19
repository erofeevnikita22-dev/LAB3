package com.example.controller;

import com.example.model.Telecast;
import com.example.repository.TelecastRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/telecasts")
public class TelecastController
{
    private final TelecastRepository repository;

    public TelecastController(TelecastRepository repository)
    {
        this.repository = repository;
    }

    @GetMapping(produces = {"application/json", "application/xml"})
    public Page<Telecast> getAll(@RequestParam Optional<Long> masterId, Pageable pageable)
    {
        return masterId.isPresent() ? repository.findByMasterId(masterId.get(), pageable) : repository.findAll(pageable);
    }

    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<Telecast> getById(@PathVariable Long id)
    {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public ResponseEntity<Telecast> create(@Valid @RequestBody Telecast telecast, UriComponentsBuilder uriBuilder)
    {
        Telecast saved = repository.save(telecast);
        URI location = uriBuilder.path("/api/telecasts/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping(value = "/{id}", consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public ResponseEntity<Telecast> update(@PathVariable Long id, @Valid @RequestBody Telecast details)
    {
        return repository.findById(id).map(telecast ->
        {
            telecast.setTitle(details.getTitle());
            telecast.setYear(details.getYear());
            telecast.setMaster(details.getMaster());
            return ResponseEntity.ok(repository.save(telecast));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id)
    {
        return repository.findById(id).map(telecast ->
        {
            repository.delete(telecast);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
