package com.ohgiraffers.section01.connection;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Application2 {

    public static void main(String[] args) {

        Properties prop = new Properties();
        Connection con = null;

        try {
            /* src/main/resources 아래 파일은 실행할 때 classpath에 들어간다.
             * 그래서 작업 폴더가 어디든 같은 경로("config/jdbc-config.properties")로 읽을 수 있다.
             * 이전 방식: prop.load(new FileReader("src/main/java/…/jdbc-config.properties"))
             *          작업 폴더가 프로젝트 폴더가 아니면 FileNotFoundException이 난다. */
            InputStream is = Application2.class.getClassLoader().getResourceAsStream("config/jdbc-config.properties");
            prop.load(is);
            is.close();

            String url = prop.getProperty("url");

            /* prop 안의 user·password를 그대로 넘긴다 */
            con = DriverManager.getConnection(url, prop);

            System.out.println("연결 성공: " + con.isValid(1));
            System.out.println("연결한 데이터베이스: " + con.getCatalog());
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}