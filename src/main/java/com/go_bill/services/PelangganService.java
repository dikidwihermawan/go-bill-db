package com.go_bill.services;

import com.go_bill.connections.JdbcQueryHelper;
import com.go_bill.dto.errors.BadRequestException;
import com.go_bill.dto.errors.ResourceNotFoundException;
import com.go_bill.dto.models.PelangganDTO;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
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

    public PelangganDTO getPelanggan(Long id) {
        String sql = "SELECT * FROM tbl_pelanggan WHERE id=?";
        Map<String, Object> rows = jdbcQueryHelper.queryForSingleRow(sql, id);
        if (rows == null) {
            throw new ResourceNotFoundException("Data not found!");
        }
        return convertMapToDTO(rows);
    }

    public PelangganDTO getPelangganByKode(int kode) {
        String sql = "SELECT * FROM tbl_pelanggan WHERE kode=?";
        Map<String, Object> rows = jdbcQueryHelper.queryForSingleRow(sql, kode);
        if (rows == null) {
            throw new ResourceNotFoundException("Data not found!");
        }
        return convertMapToDTO(rows);
    }

    public PelangganDTO createPelanggan(PelangganDTO pelangganDTO) {
        Object[] valueArray = convertDtoToMap(pelangganDTO).values().toArray(new Object[0]);
        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
        String sql = "INSERT INTO tbl_pelanggan (kode, nama, tagihan) VALUES (?, ?, ?)";
        int result = jdbcQueryHelper.executeCUD(sql, newArray);
        if (result == 0) {
            throw new BadRequestException("Data not valid!");
        }
        return pelangganDTO;
    }

    public PelangganDTO updatePelanggan(Long id, PelangganDTO pelangganDTO) {
        Object[] valueArray = convertDtoToMap(pelangganDTO).values().toArray(new Object[0]);
        Object[] newArray = Arrays.copyOfRange(valueArray, 1, valueArray.length);
        String sql = "UPDATE tbl_pelanggan SET KODE = COALESCE(?, KODE), nama = COALESCE(NULLIF(?,'' ), nama) , tagihan = COALESCE(NULLIF(?,'' ), tagihan) WHERE id=" + id;
        int result = jdbcQueryHelper.executeCUD(sql, newArray);
        if (result == 0) {
            throw new ResourceNotFoundException("Data not found!");
        }
        return pelangganDTO;
    }

    public void deletePelanggan(Long id) {
        String sql = "DELETE FROM tbl_pelanggan WHERE id=?";
        int result = jdbcQueryHelper.executeCUD(sql, id);
        if (result == 0) {
            throw new ResourceNotFoundException("Data not found!");
        }

    }

    public Map<String, Object> convertDtoToMap(PelangganDTO pelangganDTO) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", pelangganDTO.getId());
        row.put("kode", pelangganDTO.getKode());
        row.put("nama", pelangganDTO.getNama());
        row.put("tagihan", pelangganDTO.getTagihan());
        return row;
    }

    public PelangganDTO setMapToDTO(Map<String, Object> row) {
        PelangganDTO pelangganDTO = new PelangganDTO();
        pelangganDTO.setId(((Number) row.get("id")).longValue());
        pelangganDTO.setKode((int) row.get("kode"));
        pelangganDTO.setNama((String) row.get("nama"));
        pelangganDTO.setTagihan((String) row.get("tagihan"));
        return pelangganDTO;
    }

    public PelangganDTO convertMapToDTO(Map<String, Object> row) {
        return new PelangganDTO(
                ((Number) row.get("id")).longValue(),
                (Integer) row.get("kode"),
                (String) row.get("nama"),
                (String) row.get("tagihan")
        );
    }

}
