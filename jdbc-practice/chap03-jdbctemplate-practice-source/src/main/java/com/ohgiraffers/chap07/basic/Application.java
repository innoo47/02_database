package com.ohgiraffers.chap07.basic;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;

import com.ohgiraffers.common.DataSourceConfig;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class Application {

    public static void main(String[] args) {

        JdbcTemplate jdbcTemplate = new JdbcTemplate(DataSourceConfig.getDataSource());

        Integer menuCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM tbl_menu", Integer.class);
        System.out.println("메뉴 수: " + menuCount);

        List<String> coffeeMenus = jdbcTemplate.query(
                "SELECT menu_code, menu_name, menu_price FROM tbl_menu WHERE category_code = ? ORDER BY menu_code",
                (rs, rowNum) -> rs.getInt("menu_code") + " " + rs.getString("menu_name") + " " + rs.getInt("menu_price"),
                8);
        for (String line : coffeeMenus) {
            System.out.println(line);
        }

        int result = jdbcTemplate.update("UPDATE tbl_menu SET menu_price = ? WHERE menu_code = ?", 9500, 16);
        System.out.println("수정 결과: " + result);
    }
}