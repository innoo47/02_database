package com.ohgiraffers.chap08.order.start;

/* 콘솔에 출력하는 내용(View) */
public class Application {

    public static void main(String[] args) {

        OrderController orderController = new OrderController();

        int before = orderController.countOrders();
        System.out.println("주문 수: " + before);

        /* 비회원 주문: 13번 메뉴 2개 + 없는 메뉴 99번 1개 */
        Order order = new Order(null);
        order.getOrderMenus().add(new OrderMenu(13, 2));
        order.getOrderMenus().add(new OrderMenu(99, 1));
        try {
            orderController.placeOrder(order);
        } catch (RuntimeException e) {
            Throwable cause = e;
            while (cause.getCause() != null) cause = cause.getCause();
            System.out.println("주문 등록 실패: " + cause.getMessage());
        }

        int after = orderController.countOrders();
        System.out.println("주문 수: " + after);
        System.out.println("주문 수 변화: " + (after - before));
    }
}