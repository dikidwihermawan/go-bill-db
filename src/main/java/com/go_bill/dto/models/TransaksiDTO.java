package com.go_bill.dto.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class TransaksiDTO {

    private Long id;
    private Long pelangganId;
    private String bulan;
    private Integer tahun;
    private double total;
    private String metode;
    private String tanggal_bayar;
    private String catatan;

}
