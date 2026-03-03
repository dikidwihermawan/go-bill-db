package com.go_bill.controllers;

import com.go_bill.dto.PelangganDTO;
import com.go_bill.services.PelangganService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pelanggan")
public class PelangganController {

    private final PelangganService pelangganService;

    public PelangganController(PelangganService pelangganService) {
        this.pelangganService = pelangganService;
    }

    @GetMapping
    public ResponseEntity<List<PelangganDTO>> getAllPelanggan() {
        List<PelangganDTO> response = pelangganService.getAllPelanggan();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PelangganDTO> getPelangganById(@PathVariable Long id) {
        PelangganDTO response = pelangganService.getPelangganById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PelangganDTO> createPelanggan(@RequestBody @Valid PelangganDTO pelangganDTO) {
        PelangganDTO response = pelangganService.createPelanggan(pelangganDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PelangganDTO> updatePelanggan(@PathVariable Long id, @Valid @RequestBody PelangganDTO pelangganDTO) {
        PelangganDTO response = pelangganService.editPelanggan(id,pelangganDTO);
        return ResponseEntity.ok(response);
    }



}
