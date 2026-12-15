package com.ohgiraffers.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

/*
 * 설정 파일의 연결 정보로 DataSource를 만든다.
 * JdbcTemplate은 Connection 대신 DataSource를 받아, 필요할 때마다 DataSource에서 연결을 얻고 다 쓰면 닫는다.
 * */
public class DataSourceConfig {

    public static DataSource getDataSource() {

        Properties prop = new Properties();

        try (InputStream is = DataSourceConfig.class.getClassLoader().getResourceAsStream("config/jdbc-config.properties")) {
            prop.load(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        /* DriverManagerDataSource: getConnection()을 부를 때마다 DriverManager로 새 연결을 만든다(커넥션 풀이 아니다) */
        return new DriverManagerDataSource(
                prop.getProperty("url"),
                prop.getProperty("user"),
                prop.getProperty("password"));
    }
}