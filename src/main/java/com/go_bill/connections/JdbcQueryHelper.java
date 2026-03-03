package com.go_bill.connections;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.ColumnMapRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Slf4j
@Configuration

public class JdbcQueryHelper {

    private final JdbcTemplate jdbcTemplate;

    public JdbcQueryHelper(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Object> queryForSingleRow(String sql, Object... params) {
        log.info("[SQL] queryForSingleRow: " + sql + " | Params: " + Arrays.toString(params));
        List<Map<String, Object>> result = jdbcTemplate.query(sql, new ColumnMapRowMapper(), params);
        return result.isEmpty() ? null : result.get(0);
    }

    public List<Map<String, Object>> queryForList(String sql, Object... params) {
        log.info("[SQL] queryForList: " + sql + " | Params: " + Arrays.toString(params));
        return jdbcTemplate.query(sql, new ColumnMapRowMapper(), params);
    }

    public int executeCUD(String sql, Object... params) {
        log.info("[SQL] executeCUD: " + sql + " | Params: " + Arrays.toString(params));
        return jdbcTemplate.update(sql, params);
    }
}
