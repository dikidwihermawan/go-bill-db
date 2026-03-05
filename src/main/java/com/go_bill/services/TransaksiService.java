package com.go_bill.services;

import com.go_bill.connections.JdbcQueryHelper;
import com.go_bill.dto.models.PelangganDTO;
import com.go_bill.dto.models.TransaksiDTO;
import com.go_bill.dto.errors.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Transactional
@Slf4j
public class TransaksiService {

    private final JdbcQueryHelper jdbcQueryHelper;

    public TransaksiService(JdbcQueryHelper jdbcQueryHelper) {
        this.jdbcQueryHelper = jdbcQueryHelper;
    }

    public List<TransaksiDTO> getAllTransaksi() {
        String sql = "SELECT t.id AS transaksi_id, " +
                "t.pelanggan_id AS pelanggan_id, " +
                "t.bulan, t.tahun, t.total, t.metode, t.tanggal_bayar, t.catatan, " +
                "p.kode AS kode_pelanggan, " +
                "p.nama AS nama_pelanggan " +
                "FROM trx_pembayaran t " +
                "JOIN tbl_pelanggan p ON t.pelanggan_id = p.id";

        List<Map<String, Object>> rows = jdbcQueryHelper.queryForList(sql);

        List<TransaksiDTO> listTransaksi = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            listTransaksi.add(setMapToDTO(row));
        }
        return listTransaksi;
    }

    public TransaksiDTO getTransaksiByKodePelanggan(Integer kode) {
        String sql = "SELECT t.id AS transaksi_id, " +
                "t.pelanggan_id AS pelanggan_id, " +
                "t.bulan, t.tahun, t.total, t.metode, t.tanggal_bayar, t.catatan, " +
                "p.kode AS kode_pelanggan, " +
                "p.nama AS nama_pelanggan " +
                "FROM trx_pembayaran t " +
                "JOIN tbl_pelanggan p ON t.pelanggan_id = p.id " +
                "WHERE p.kode=? ";
        Map<String, Object> row = jdbcQueryHelper.queryForSingleRow(sql, kode);

        if (row == null) {
            log.warn("Tidak ada data pelanggan dengan kode={}", kode);
            throw new ResourceNotFoundException("Data not found");
        }

        log.info("Data pelanggan ditemukan: {}", row);
        return convertMapToDTO(row);

    }

    public TransaksiDTO createTransaksi(TransaksiDTO transaksiDTO) {
        String sql = "INSERT INTO trx_pembayaran (pelanggan_id, bulan, tahun, total, metode, tanggal_bayar, catatan) VALUES (?,?,?,?,?,?,?)";
        Object[] valueArray = convertDtoToMap(transaksiDTO).values().toArray(new Object[0]);
        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
        int result = jdbcQueryHelper.executeCUD(sql, newArray);
        return transaksiDTO;
    }

    public TransaksiDTO updateTransaksi(Long id, TransaksiDTO transaksiDTO) {
        Object[] valueArray = convertDtoToMap(transaksiDTO).values().toArray(new Object[0]);
        Object[] newArray = Arrays.copyOfRange(valueArray, 2, valueArray.length);
        String sql = "UPDATE trx_pembayaran SET bulan = COALESCE(NULLIF(?,'' ), bulan), tahun = COALESCE(?, tahun), total = COALESCE(?, total), metode = COALESCE(NULLIF(?,'' ), metode), tanggal_bayar = COALESCE(NULLIF(?,'' ), tanggal_bayar), catatan = COALESCE(NULLIF(?,'' ), catatan) WHERE id = " + id;
        int result = jdbcQueryHelper.executeCUD(sql, newArray);
        return transaksiDTO;
    }

    public void deleteTransaksiById(Long id) {
        String sql = "DELETE FROM trx_pembayaran WHERE id=?";
        int row = jdbcQueryHelper.executeCUD(sql, id);
        if (row == 0) {
            throw new ResourceNotFoundException("Data not found!");
        }
    }

    public Map<String, Object> convertDtoToMap(TransaksiDTO transaksiDTO) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", transaksiDTO.getId());
        row.put("pelanggan_id", transaksiDTO.getPelanggan_id());
        row.put("bulan", transaksiDTO.getBulan());
        row.put("tahun", transaksiDTO.getTahun());
        row.put("total", transaksiDTO.getTotal());
        row.put("metode", transaksiDTO.getMetode());
        row.put("tanggal_bayar", transaksiDTO.getTanggal_bayar());
        row.put("catatan", transaksiDTO.getCatatan());
        return row;
    }

    public TransaksiDTO setMapToDTO(Map<String, Object> row) {
        TransaksiDTO transaksiDTO = new TransaksiDTO();
        transaksiDTO.setId(((Number) row.get("transaksi_id")).longValue());
        transaksiDTO.setPelanggan_id(((Number) row.get("pelanggan_id")).longValue());
        transaksiDTO.setKode_pelanggan(((Number) row.get("kode_pelanggan")).intValue());
        transaksiDTO.setNama_pelanggan((String) row.get("nama_pelanggan"));
        transaksiDTO.setBulan((String) row.get("bulan"));
        transaksiDTO.setTahun(((Number) row.get("tahun")).intValue());
        transaksiDTO.setTotal(((Number) row.get("total")).doubleValue());
        transaksiDTO.setMetode((String) row.get("metode"));
        transaksiDTO.setTanggal_bayar((String) row.get("tanggal_bayar"));
        transaksiDTO.setCatatan((String) row.get("catatan"));
        return transaksiDTO;
    }

    public TransaksiDTO convertMapToDTO(Map<String, Object> row) {
        return new TransaksiDTO(
                ((Number) row.get("pelanggan_id")).longValue(),
                ((Number) row.get("transaksi_id")).longValue(),
                ((Number) row.get("kode_pelanggan")).intValue(),
                (String) row.get("nama_pelanggan"),
                (String) row.get("bulan"),
                ((Number) row.get("tahun")).intValue(),
                ((Number) row.get("total")).doubleValue(),
                (String) row.get("metode"),
                (String) row.get("tanggal_bayar"),
                (String) row.get("catatan")
        );
    }


}
