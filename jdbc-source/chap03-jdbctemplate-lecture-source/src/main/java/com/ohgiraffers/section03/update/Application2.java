package com.ohgiraffers.section03.update;

import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import com.ohgiraffers.common.DataSourceConfig;

public class Application2 {

    public static void main(String[] args) {

        JdbcTemplate jdbcTemplate = new JdbcTemplate(DataSourceConfig.getDataSource());

        String sql = """
                INSERT
                  INTO tbl_menu
                (
                  menu_name, menu_price,
                  category_code, orderable_status
                )
                VALUES
                (?, ?, ?, ?)
                """;

        /* KeyHolder: INSERT 뒤 AUTO_INCREMENT가 만든 키를 받아 두는 그릇 */
        KeyHolder keyHolder = new GeneratedKeyHolder();

        /* 키를 받으려면 PreparedStatement를 직접 만드는 방법(PreparedStatementCreator)을 넘긴다.
         * JdbcTemplate이 연결을 열고 이 람다에 넘겨 준다 */
        int result = jdbcTemplate.update(con -> {
            PreparedStatement pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, "봉골레청국장");
            pstmt.setInt(2, 12000);
            pstmt.setInt(3, 4);
            pstmt.setString(4, "Y");
            return pstmt;
        }, keyHolder);

        System.out.println("등록 결과: " + result);
        System.out.println("새 메뉴 번호: " + keyHolder.getKey().intValue());
    }
}