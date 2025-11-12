package com.debby.gaji.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.debby.gaji.model.Gaji;
import com.debby.gaji.repository.GajiRepository;

import java.util.List;

import com.debby.gaji.service.GajiService;

@RestController
@RequestMapping("/api/gaji")

public class GajiController {

    @Autowired
    private GajiService gajiService;

    @GetMapping
     public List<Gaji> getAllGaji() {
        return gajiService.getAllGaji();
    }

     @GetMapping("/{id}")
    public ResponseEntity<Gaji> getGajiById(@PathVariable Long id) {
        Gaji gaji = gajiService.getGajiById(id);
        return gaji != null ? ResponseEntity.ok(gaji) : ResponseEntity.notFound().build();
    }

     @PostMapping
    public Gaji createGaji(@RequestBody Gaji gaji) {
        return gajiService.createGaji(gaji);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGaji(@PathVariable Long id) {
        gajiService.deleteGaji(id);
        return ResponseEntity.ok().build();
    }
}
