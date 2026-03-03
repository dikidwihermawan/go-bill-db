package com.go_bill.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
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
    private String nama;
    private String bulan;
    private Integer tahun;
    private Double total;
    private String metode;
    private String tanggal_bayar;
    private String catatan;

    // Jika pake DTO
//    private Long id;
//    @NotBlank(message = "Nama tidak boleh kosong!")
//    private String nama;
//    @NotBlank(message = "Bulan tidak boleh kosong!")
//    private String bulan;
//    @NotNull(message = "Tahun tidak boleh kosong!")
//    private Integer tahun;
//    @NotNull(message = "Total tidak boleh kosong!")
//    @Positive(message = "Total tidak boleh 0 !")
//    @PositiveOrZero(message = "Total tidak boleh kurang dari 0 !")
//    private Double total;
//    @NotBlank(message = "Metode tidak boleh kosong!")
//    private String metode;
//    @NotBlank(message = "Tanggal Bayar tidak boleh kosong!")
//    private String tanggal_bayar;
//    @NotBlank(message = "Catatan tidak boleh kosong!")
//    private String catatan;

}
