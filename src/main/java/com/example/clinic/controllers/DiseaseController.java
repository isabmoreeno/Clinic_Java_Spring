package com.example.clinic.controllers;

import com.example.clinic.dtos.DiseaseRequest;
import com.example.clinic.dtos.DiseaseResponse;
import com.example.clinic.services.DiseaseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("diseases")
public class DiseaseController {

    @Autowired
    private DiseaseService service;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<DiseaseResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET BY ID
    @GetMapping("{id}")
    public ResponseEntity<DiseaseResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // POST
    @PostMapping
    public ResponseEntity<DiseaseResponse> save(@Valid @RequestBody DiseaseRequest request) {
        DiseaseResponse response = service.save(request);
        
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        
        return ResponseEntity.created(location).body(response);
    }

    // PUT
    @PutMapping("{id}")
    public ResponseEntity<DiseaseResponse> update(@PathVariable Long id, @Valid @RequestBody DiseaseRequest request) {
        DiseaseResponse response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    // DELETE BY ID
    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}