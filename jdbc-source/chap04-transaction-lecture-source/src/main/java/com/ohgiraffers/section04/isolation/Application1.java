package com.ohgiraffers.section04.isolation;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * 두 연결로 보는 격리 수준 1: 커밋하지 않은 값을 다른 연결이 읽을 수 있는가(Dirty Read)
 * 연결 A가 가격을 바꾸고 아직 커밋하지 않은 상태에서, 연결 B가 같은 행을 읽는다.
 * */
public class Application1 {

    public static void main(String[] args) {

        try (Connection a = getConnection();
             Connection b = getConnection()) {

            System.out.println("기본 격리 수준: " + isolation(b));

            a.setAutoCommit(false);
            try (Statement stmt = a.createStatement()) {
                stmt.executeUpdate("UPDATE tbl_menu SET menu_price = 9999 WHERE menu_code = 1");
            }
            System.out.println("A: 1번 메뉴 가격을 9999로 바꿈(커밋 안 함)");

            /* REPEATABLE READ(기본값): 커밋된 값만 읽는다 */
            System.out.println("B(REPEATABLE READ): " + price(b));

            /* READ UNCOMMITTED: 커밋하지 않은 값까지 읽는다 */
            b.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
            System.out.println("B(READ UNCOMMITTED): " + price(b));

            a.rollback();
            System.out.println("A: rollback");
            System.out.println("B(READ UNCOMMITTED): " + price(b));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static int price(Connection con) throws SQLException {
        try (PreparedStatement pstmt = con.prepareStatement("SELECT menu_price FROM tbl_menu WHERE menu_code = 1");
             ResultSet rset = pstmt.executeQuery()) {
            rset.next();
            return rset.getInt("menu_price");
        }
    }

    private static String isolation(Connection con) throws SQLException {
        try (Statement stmt = con.createStatement();
             ResultSet rset = stmt.executeQuery("SELECT @@transaction_isolation")) {
            rset.next();
            return rset.getString(1);
        }
    }
}