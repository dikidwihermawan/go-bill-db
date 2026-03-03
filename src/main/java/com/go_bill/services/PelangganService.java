package com.go_bill.services;

import com.go_bill.connections.JdbcQueryHelper;
import com.go_bill.dto.PelangganDTO;
import com.go_bill.dto.errors.BadRequestException;
import com.go_bill.dto.errors.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Transactional
@Slf4j
public class PelangganService {

    private final JdbcQueryHelper jdbcQueryHelper;

    public PelangganService(JdbcQueryHelper jdbcQueryHelper) {
        this.jdbcQueryHelper = jdbcQueryHelper;
    }

    public List<PelangganDTO> getAllPelanggan() {
        String sql = "SELECT * FROM tbl_pelanggan";
        List<Map<String, Object>> rows = jdbcQueryHelper.queryForList(sql);

        List<PelangganDTO> listPelanggan = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            listPelanggan.add(setMapToDTO(row));
        }
        return listPelanggan;
    }

    public PelangganDTO getPelangganById(Long id) {
        String sql = "SELECT * FROM tbl_pelanggan WHERE id=?";
        Map<String, Object> row = jdbcQueryHelper.queryForSingleRow(sql, id);

        if (row == null) {
            log.warn("Tidak ada data dengan id={}", id);
            throw new ResourceNotFoundException("Data not found");
        }

        log.info("Data pelanggan ditemukan: {}", row);
        return convertMapToDTO(row);

    }

    public PelangganDTO createPelanggan(PelangganDTO pelangganDTO) {
        String sql = "INSERT INTO tbl_pelanggan (nama,bulan,tahun,total,metode,tanggal_bayar,catatan) VALUES (?,?,?,?,?,?,?)";
        Object[] valueArray = convertDtoToMap(pelangganDTO).values().toArray(new Object[0]);
        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
        int result = jdbcQueryHelper.executeCUD(sql, newArray);
        return pelangganDTO;
    }

    public PelangganDTO editPelanggan(Long id, PelangganDTO pelangganDTO) {
        Object[] valueArray = convertDtoToMap(pelangganDTO).values().toArray(new Object[0]);
        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
        String sql = "UPDATE tbl_pelanggan SET nama = COALESCE(NULLIF(?,'' ), nama), bulan = COALESCE(NULLIF(?,'' ), bulan), tahun = COALESCE(?, tahun), total = COALESCE(?, total), metode = COALESCE(NULLIF(?,'' ), metode), tanggal_bayar = COALESCE(NULLIF(?,'' ), tanggal_bayar), catatan = COALESCE(NULLIF(?,'' ), catatan) WHERE id = " + id;
        int result = jdbcQueryHelper.executeCUD(sql, newArray);
        return pelangganDTO;
    }

    public Map<String, Object> convertDtoToMap(PelangganDTO pelangganDTO) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", pelangganDTO.getId());
        row.put("nama", pelangganDTO.getNama());
        row.put("bulan", pelangganDTO.getBulan());
        row.put("tahun", pelangganDTO.getTahun());
        row.put("total", pelangganDTO.getTotal());
        row.put("metode", pelangganDTO.getMetode());
        row.put("tanggal_bayar", pelangganDTO.getTanggal_bayar());
        row.put("catatan", pelangganDTO.getCatatan());
        return row;
    }

    public PelangganDTO setMapToDTO(Map<String, Object> row) {
        PelangganDTO pelangganDTO = new PelangganDTO();
        pelangganDTO.setId(((Number) row.get("id")).longValue());
        pelangganDTO.setNama((String) row.get("nama"));
        pelangganDTO.setBulan((String) row.get("bulan"));
        pelangganDTO.setTahun((Integer) row.get("tahun"));
        pelangganDTO.setTotal((double) row.get("total"));
        pelangganDTO.setMetode((String) row.get("metode"));
        pelangganDTO.setTanggal_bayar((String) row.get("tanggal_bayar"));
        pelangganDTO.setCatatan((String) row.get("catatan"));
        return pelangganDTO;
    }

    public PelangganDTO convertMapToDTO(Map<String, Object> row) {
        return new PelangganDTO(
                ((Number) row.get("id")).longValue(),
                (String) row.get("nama"),
                (String) row.get("bulan"),
                (Integer) row.get("tahun"),
                (double) row.get("total"),
                (String) row.get("metode"),
                (String) row.get("tanggal_bayar"),
                (String) row.get("catatan")
        );
    }


}
