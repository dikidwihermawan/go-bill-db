package com.go_bill.dto.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class PelangganDTO {
    private Long id;
    private int kode;
    private String nama;
    private String tagihan;
}
