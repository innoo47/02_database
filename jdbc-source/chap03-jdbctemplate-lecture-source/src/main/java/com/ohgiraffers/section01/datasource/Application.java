package com.ohgiraffers.section01.datasource;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;

import com.ohgiraffers.common.DataSourceConfig;

public class Application {

    public static void main(String[] args) {

        /* DataSource: 연결을 만들어 주는 객체(javax.sql 표준 인터페이스) */
        DataSource dataSource = DataSourceConfig.getDataSource();

        /* DataSource에서 직접 연결을 얻어 볼 수도 있다 */
        try (Connection con = dataSource.getConnection()) {
            System.out.println("연결 성공: " + con.isValid(1));
            System.out.println("연결한 데이터베이스: " + con.getCatalog());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        /* JdbcTemplate은 DataSource 하나로 만든다. 연결 얻기·닫기는 JdbcTemplate이 맡는다 */
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        System.out.println("JdbcTemplate 준비: " + (jdbcTemplate.getDataSource() == dataSource));
    }
}