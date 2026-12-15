package com.ohgiraffers.section01.autocommit;

/*
 * controller 계층 : View가 넘긴 값을 확인하고 Service를 부른다
 * 트랜잭션은 여기서 다루지 않는다(업무 흐름을 아는 Service가 맡는다)
 * */
public class OrderController {

    private OrderService orderService = new OrderService();

    public int placeOrder(Order order) {

        /* 담은 메뉴가 없으면 주문하지 않고 「등록된 주문 없음(0)」을 돌려준다 */
        if (order.getOrderMenus().isEmpty()) {
            return 0;
        }
        return orderService.placeOrder(order);
    }

    public int countOrders() {
        return orderService.countOrders();
    }
}