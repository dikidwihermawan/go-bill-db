package com.go_bill.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trx_pembayaran")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long pelangganId;
    private String bulan;
    private Integer tahun;
    private double total;
    private String metode;
    private String tanggal_bayar;
    private String catatan;
}
