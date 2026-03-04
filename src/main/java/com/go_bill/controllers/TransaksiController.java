package com.go_bill.controllers;

import com.go_bill.dto.models.TransaksiDTO;
import com.go_bill.services.TransaksiService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

//    private final TransaksiService transaksiService;
//
//    public TransaksiController(TransaksiService transaksiService) {
//        this.transaksiService = transaksiService;
//    }
//
//    @GetMapping
//    public ResponseEntity<List<TransaksiDTO>> getAllPelanggan() {
//        List<TransaksiDTO> response = transaksiService.getAllPelanggan();
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<TransaksiDTO> getPelangganById(@PathVariable Long id) {
//        TransaksiDTO response = transaksiService.getPelangganById(id);
//        return ResponseEntity.ok(response);
//    }
//
//    @PostMapping
//    public ResponseEntity<TransaksiDTO> createPelanggan(@RequestBody @Valid TransaksiDTO transaksiDTO) {
//        TransaksiDTO response = transaksiService.createPelanggan(transaksiDTO);
//        return ResponseEntity.ok(response);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<TransaksiDTO> updatePelanggan(@PathVariable Long id, @Valid @RequestBody TransaksiDTO transaksiDTO) {
//        TransaksiDTO response = transaksiService.editPelanggan(id, transaksiDTO);
//        return ResponseEntity.ok(response);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deletePelanggan(@PathVariable Long id) {
//        transaksiService.deletePelanggan(id);
//        return ResponseEntity.ok("Data has been deleted!");
//    }



}
