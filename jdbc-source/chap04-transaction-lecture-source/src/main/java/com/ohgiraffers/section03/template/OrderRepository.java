package com.ohgiraffers.section03.template;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Types;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

/* JdbcTemplate 판 OrderRepository. Connection을 받지 않는다 */
public class OrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertOrder(Order order) {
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
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            if (order.getCustomerCode() == null) {
                pstmt.setNull(1, Types.INTEGER);
            } else {
                pstmt.setInt(1, order.getCustomerCode());
            }
            return pstmt;
        }, keyHolder);
        return keyHolder.getKey().intValue();
    }

    public int insertOrderMenu(OrderMenu orderMenu) {
        String sql = """
                INSERT
                  INTO tbl_order_menu
                (
                  order_code, menu_code, order_amount
                )
                VALUES
                (?, ?, ?)
                """;
        return jdbcTemplate.update(sql, orderMenu.getOrderCode(), orderMenu.getMenuCode(), orderMenu.getOrderAmount());
    }

    public int updateTotalPrice(int orderCode) {
        String sql = """
                UPDATE tbl_order
                   SET total_order_price = (SELECT SUM(m.menu_price * om.order_amount)
                                              FROM tbl_order_menu om
                                              JOIN tbl_menu m ON om.menu_code = m.menu_code
                                             WHERE om.order_code = ?)
                 WHERE order_code = ?
                """;
        return jdbcTemplate.update(sql, orderCode, orderCode);
    }

    public int selectTotalPrice(int orderCode) {
        return jdbcTemplate.queryForObject("SELECT total_order_price FROM tbl_order WHERE order_code = ?", Integer.class, orderCode);
    }

    public int countOrders() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM tbl_order", Integer.class);
    }
}