package com.go_bill.controllers;

import com.go_bill.dto.models.PelangganDTO;
import com.go_bill.services.PelangganService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pelanggan")
public class PelangganController {
    private final PelangganService pelangganService;

    public PelangganController(PelangganService pelangganService) {
        this.pelangganService = pelangganService;
    }

    @GetMapping
    public ResponseEntity<List<PelangganDTO>> getAllPelanggan() {
        List<PelangganDTO> pelangganDTO = pelangganService.getAllPelanggan();
        return ResponseEntity.ok(pelangganDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PelangganDTO> getPelanggan(@PathVariable Long id) {

        PelangganDTO pelangganDTO = pelangganService.getPelanggan(id);
        return ResponseEntity.ok(pelangganDTO);
    }

    @GetMapping("/kode/{kode}")
    public ResponseEntity<PelangganDTO> getPelangganByKode(@PathVariable int kode) {
        PelangganDTO pelangganDTO = pelangganService.getPelangganByKode(kode);
        return ResponseEntity.ok(pelangganDTO);
    }

    @PostMapping
    public ResponseEntity<PelangganDTO> createPelanggan(@RequestBody PelangganDTO pelangganDTO) {
        PelangganDTO pelangganDTO1 = pelangganService.createPelanggan(pelangganDTO);
        return ResponseEntity.ok(pelangganDTO1);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PelangganDTO> updatePelanggan(@PathVariable Long id, @RequestBody PelangganDTO pelangganDTO) {
        PelangganDTO pelangganDTO1 = pelangganService.updatePelanggan(id, pelangganDTO);
        return ResponseEntity.ok(pelangganDTO1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePelanggan(@PathVariable Long id) {
        pelangganService.deletePelanggan(id);
        return ResponseEntity.ok("Data has been deleted!");
    }


}
