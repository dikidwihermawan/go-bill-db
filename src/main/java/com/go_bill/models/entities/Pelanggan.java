package com.go_bill.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tbl_pelanggan")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Pelanggan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nama;
    private String bulan;
    private Integer tahun;
    private double total;
    private String metode;
    private String tanggal_bayar;
    private String catatan;
}
