package com.cabservice.Controller;


import com.cabservice.Entity.Cab;
import com.cabservice.Service.CabService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cabs")
public class CabController {

    private final CabService cabService;

    public CabController(CabService cabService) {
        this.cabService = cabService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Cab> createCab(@RequestBody Cab cab) {
        return ResponseEntity.ok(cabService.createCab(cab));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Cab>> getAllCabs() {
        return ResponseEntity.ok(cabService.getAllCabs());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Cab> getCabById(@PathVariable UUID id) {
        return cabService.getCabById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCab(@PathVariable UUID id) {
        cabService.deleteCab(id);
        return ResponseEntity.noContent().build();
    }
}

