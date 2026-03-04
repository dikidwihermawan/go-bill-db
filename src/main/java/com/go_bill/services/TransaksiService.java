package com.go_bill.services;

import com.go_bill.connections.JdbcQueryHelper;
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

//    private final JdbcQueryHelper jdbcQueryHelper;
//
//    public TransaksiService(JdbcQueryHelper jdbcQueryHelper) {
//        this.jdbcQueryHelper = jdbcQueryHelper;
//    }
//
//    public List<TransaksiDTO> getAllPelanggan() {
//        String sql = "SELECT * FROM tbl_pelanggan";
//        List<Map<String, Object>> rows = jdbcQueryHelper.queryForList(sql);
//
//        List<TransaksiDTO> listPelanggan = new ArrayList<>();
//        for (Map<String, Object> row : rows) {
//            listPelanggan.add(setMapToDTO(row));
//        }
//        return listPelanggan;
//    }
//
//    public TransaksiDTO getPelangganById(Long id) {
//        String sql = "SELECT * FROM tbl_pelanggan WHERE id=?";
//        Map<String, Object> row = jdbcQueryHelper.queryForSingleRow(sql, id);
//
//        if (row == null) {
//            log.warn("Tidak ada data dengan id={}", id);
//            throw new ResourceNotFoundException("Data not found");
//        }
//
//        log.info("Data pelanggan ditemukan: {}", row);
//        return convertMapToDTO(row);
//
//    }
//
//    public TransaksiDTO createPelanggan(TransaksiDTO transaksiDTO) {
//        String sql = "INSERT INTO tbl_pelanggan (nama,bulan,tahun,total,metode,tanggal_bayar,catatan) VALUES (?,?,?,?,?,?,?)";
//        Object[] valueArray = convertDtoToMap(transaksiDTO).values().toArray(new Object[0]);
//        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
//        int result = jdbcQueryHelper.executeCUD(sql, newArray);
//        return transaksiDTO;
//    }
//
//    public TransaksiDTO editPelanggan(Long id, TransaksiDTO transaksiDTO) {
//        Object[] valueArray = convertDtoToMap(transaksiDTO).values().toArray(new Object[0]);
//        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
//        String sql = "UPDATE tbl_pelanggan SET nama = COALESCE(NULLIF(?,'' ), nama), bulan = COALESCE(NULLIF(?,'' ), bulan), tahun = COALESCE(?, tahun), total = COALESCE(?, total), metode = COALESCE(NULLIF(?,'' ), metode), tanggal_bayar = COALESCE(NULLIF(?,'' ), tanggal_bayar), catatan = COALESCE(NULLIF(?,'' ), catatan) WHERE id = " + id;
//        int result = jdbcQueryHelper.executeCUD(sql, newArray);
//        return transaksiDTO;
//    }
//
//    public void deletePelanggan(Long id) {
//        String sql = "DELETE FROM tbl_pelanggan WHERE id=?";
//        int row = jdbcQueryHelper.executeCUD(sql, id);
//        log.info("row affected: " + row);
//        if (row == 0) {
//            throw new ResourceNotFoundException("Data not found!");
//        }
//    }
//
//    public Map<String, Object> convertDtoToMap(TransaksiDTO transaksiDTO) {
//        Map<String, Object> row = new LinkedHashMap<>();
//        row.put("id", transaksiDTO.getId());
//        row.put("pelanggan_id", transaksiDTO.getPelangganId());
//        row.put("bulan", transaksiDTO.getBulan());
//        row.put("tahun", transaksiDTO.getTahun());
//        row.put("total", transaksiDTO.getTotal());
//        row.put("metode", transaksiDTO.getMetode());
//        row.put("tanggal_bayar", transaksiDTO.getTanggal_bayar());
//        row.put("catatan", transaksiDTO.getCatatan());
//        return row;
//    }
//
//    public TransaksiDTO setMapToDTO(Map<String, Object> row) {
//        TransaksiDTO transaksiDTO = new TransaksiDTO();
//        transaksiDTO.setId(((Number) row.get("id")).longValue());
//        transaksiDTO.getPelangganId((Integer) row.get("pelanggan_id"));
//        transaksiDTO.setBulan((String) row.get("bulan"));
//        transaksiDTO.setTahun((Integer) row.get("tahun"));
//        transaksiDTO.setTotal((double) row.get("total"));
//        transaksiDTO.setMetode((String) row.get("metode"));
//        transaksiDTO.setTanggal_bayar((String) row.get("tanggal_bayar"));
//        transaksiDTO.setCatatan((String) row.get("catatan"));
//        return transaksiDTO;
//    }
//
//    public TransaksiDTO convertMapToDTO(Map<String, Object> row) {
//        return new TransaksiDTO(
//                ((Number) row.get("id")).longValue(),
//                (String) row.get("nama"),
//                (String) row.get("bulan"),
//                (Integer) row.get("tahun"),
//                (double) row.get("total"),
//                (String) row.get("metode"),
//                (String) row.get("tanggal_bayar"),
//                (String) row.get("catatan")
//        );
//    }


}
