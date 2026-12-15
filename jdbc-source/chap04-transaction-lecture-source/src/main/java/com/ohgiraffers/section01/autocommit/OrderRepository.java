package com.ohgiraffers.section01.autocommit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

public class OrderRepository {

    /* 주문 한 행을 합계 0으로 먼저 등록하고, 만들어진 주문 번호를 돌려준다(합계는 주문 메뉴를 담은 뒤 계산한다) */
    public int insertOrder(Connection con, Order order) {

        String sql = """
                INSERT
                  INTO tbl_order
                (
                  order_date, order_time,
                  total_order_price, customer_code
                )
                VALUES
                (CURDATE(), CURTIME(), 0, ?)
                """;
        int orderCode = 0;

        try (PreparedStatement pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (order.getCustomerCode() == null) {
                pstmt.setNull(1, Types.INTEGER);
            } else {
                pstmt.setInt(1, order.getCustomerCode());
            }
            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    orderCode = keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return orderCode;
    }

    /* 주문 메뉴 한 행. 없는 메뉴 번호면 FOREIGN KEY 때문에 SQLException이 난다 */
    public int insertOrderMenu(Connection con, OrderMenu orderMenu) {

        String sql = """
                INSERT
                  INTO tbl_order_menu
                (
                  order_code, menu_code, order_amount
                )
                VALUES
                (?, ?, ?)
                """;

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, orderMenu.getOrderCode());
            pstmt.setInt(2, orderMenu.getMenuCode());
            pstmt.setInt(3, orderMenu.getOrderAmount());
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /* 담긴 주문 메뉴로 합계를 계산해 주문 행에 넣는다 */
    public int updateTotalPrice(Connection con, int orderCode) {

        String sql = """
                UPDATE tbl_order
                   SET total_order_price = (SELECT SUM(m.menu_price * om.order_amount)
                                              FROM tbl_order_menu om
                                              JOIN tbl_menu m ON om.menu_code = m.menu_code
                                             WHERE om.order_code = ?)
                 WHERE order_code = ?
                """;

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, orderCode);
            pstmt.setInt(2, orderCode);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int selectTotalPrice(Connection con, int orderCode) {

        try (PreparedStatement pstmt = con.prepareStatement("SELECT total_order_price FROM tbl_order WHERE order_code = ?")) {
            pstmt.setInt(1, orderCode);
            try (ResultSet rset = pstmt.executeQuery()) {
                return rset.next() ? rset.getInt("total_order_price") : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int countOrders(Connection con) {

        try (PreparedStatement pstmt = con.prepareStatement("SELECT COUNT(*) FROM tbl_order");
             ResultSet rset = pstmt.executeQuery()) {
            rset.next();
            return rset.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}