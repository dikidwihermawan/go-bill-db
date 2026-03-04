package com.go_bill.models;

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
    private int kode;
    private String nama;
    private String tagihan;
}
