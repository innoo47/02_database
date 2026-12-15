package com.ohgiraffers.section03.template;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import com.ohgiraffers.common.DataSourceConfig;

/*
 * TransactionTemplate: execute( ) 안의 작업을 한 트랜잭션으로 실행한다.
 * 끝까지 성공하면 commit, 안에서 RuntimeException이 나면 rollback을 대신 해 준다.
 * JdbcTemplate과 트랜잭션 관리자가 같은 DataSource를 써야 같은 연결로 묶인다.
 * */
public class OrderService {

    private final DataSource dataSource = DataSourceConfig.getDataSource();
    private final OrderRepository orderRepository = new OrderRepository(new JdbcTemplate(dataSource));
    private final TransactionTemplate transactionTemplate = new TransactionTemplate(new DataSourceTransactionManager(dataSource));

    public int placeOrder(Order order) {
        return transactionTemplate.execute(status -> {

            int orderCode = orderRepository.insertOrder(order);               // 1. 주문
            order.setOrderCode(orderCode);

            for (OrderMenu orderMenu : order.getOrderMenus()) {                // 2. 주문 메뉴
                orderMenu.setOrderCode(orderCode);
                orderRepository.insertOrderMenu(orderMenu);
            }

            orderRepository.updateTotalPrice(orderCode);                       // 3. 합계
            order.setTotalOrderPrice(orderRepository.selectTotalPrice(orderCode));
            return orderCode;
        });
    }

    public int countOrders() {
        return orderRepository.countOrders();
    }
}