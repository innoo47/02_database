package com.ohgiraffers.section02.manual;

import java.sql.Connection;
import java.sql.SQLException;

import static com.ohgiraffers.common.JDBCTemplate.*;

/*
 * 이전 방식: 자동 커밋(기본값) 그대로 주문을 등록한다.
 * INSERT가 하나씩 실행될 때마다 바로 반영되므로, 중간에 실패하면 앞에서 실행한 INSERT는 그대로 남는다.
 * */
public class OrderService {

    private OrderRepository orderRepository = new OrderRepository();

    public int placeOrder(Order order) {

        Connection con = getConnection();

        try {

            con.setAutoCommit(false);   // 여기에 수동 커밋을 설정해야 함

            int orderCode = orderRepository.insertOrder(con, order);          // 1. 주문
            order.setOrderCode(orderCode);

            for (OrderMenu orderMenu : order.getOrderMenus()) {                // 2. 주문 메뉴
                orderMenu.setOrderCode(orderCode);
                orderRepository.insertOrderMenu(con, orderMenu);
            }

            orderRepository.updateTotalPrice(con, orderCode);                  // 3. 합계
            order.setTotalOrderPrice(orderRepository.selectTotalPrice(con, orderCode));

            con.commit();
            return orderCode;

        } catch (SQLException e) {
            rollback(con);
            throw new RuntimeException(e);
        } finally {
            close(con);
        }
    }

    public int countOrders() {
        try (Connection con = getConnection()) {
            return orderRepository.countOrders(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}