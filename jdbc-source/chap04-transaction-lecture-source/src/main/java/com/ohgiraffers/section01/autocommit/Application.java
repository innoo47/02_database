package com.ohgiraffers.section01.autocommit;

/* 콘솔에 출력하는 내용(View) */
public class Application {

    public static void main(String[] args) {

        OrderController orderController = new OrderController();
        System.out.println("주문 수: " + orderController.countOrders());

        /* 정상 주문: 회원 3, 1번 메뉴 1개 + 16번 메뉴 1개 */
        Order order = new Order(3);
        order.getOrderMenus().add(new OrderMenu(1, 1));
        order.getOrderMenus().add(new OrderMenu(16, 1));
        int orderCode = orderController.placeOrder(order);
        System.out.println("주문 번호: " + orderCode + ", 합계: " + order.getTotalOrderPrice());

        int before = orderController.countOrders();
        System.out.println("주문 수: " + before);

        /* 실패 주문: 두 번째 메뉴 번호 99는 없는 메뉴다 */
        Order failOrder = new Order(3);
        failOrder.getOrderMenus().add(new OrderMenu(1, 1));
        failOrder.getOrderMenus().add(new OrderMenu(99, 1));
        try {
            orderController.placeOrder(failOrder);
        } catch (RuntimeException e) {
            System.out.println("주문 등록 실패: " + rootMessage(e));
        }

        int after = orderController.countOrders();
        System.out.println("주문 수: " + after);
        System.out.println("실패 입력 뒤 주문 수 변화: " + (after - before));
    }

    /* 예외를 감싼 예외가 있으면 가장 안쪽(DB가 보낸) 오류 문구를 꺼낸다 */
    private static String rootMessage(Throwable e) {
        while (e.getCause() != null) e = e.getCause();
        return e.getMessage();
    }
}