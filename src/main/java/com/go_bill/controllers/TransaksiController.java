package com.go_bill.controllers;

import com.go_bill.dto.models.PelangganDTO;
import com.go_bill.dto.models.TransaksiDTO;
import com.go_bill.services.PelangganService;
import com.go_bill.services.TransaksiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

    private final TransaksiService transaksiService;
    private final PelangganService pelangganService;

    public TransaksiController(TransaksiService transaksiService, PelangganService pelangganService) {
        this.transaksiService = transaksiService;
        this.pelangganService = pelangganService;
    }

    @GetMapping
    public ResponseEntity<List<TransaksiDTO>> getAllTransaksi() {
        List<TransaksiDTO> response = transaksiService.getAllTransaksi();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{kode}")
    public ResponseEntity<TransaksiDTO> getTransaksiByKodePelanggan(@PathVariable Integer kode) {
        TransaksiDTO response = transaksiService.getTransaksiByKodePelanggan(kode);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pelanggan/{kode}")
    public ResponseEntity<PelangganDTO> getPelangganByKode(@PathVariable Integer kode) {
        PelangganDTO response = pelangganService.getPelangganByKode(kode);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<TransaksiDTO> createTransaksi(@RequestBody TransaksiDTO transaksiDTO) {
        TransaksiDTO response = transaksiService.createTransaksi(transaksiDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransaksiDTO> updateTransaksi(@PathVariable Long id, @RequestBody TransaksiDTO transaksiDTO) {
        TransaksiDTO response = transaksiService.updateTransaksi(id, transaksiDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaksiById(@PathVariable Long id) {
        transaksiService.deleteTransaksiById(id);
        return ResponseEntity.ok("Data has been deleted!");
    }


}
