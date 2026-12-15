package com.ohgiraffers.section04.delete;

public class Application {

    public static void main(String[] args) {

        MenuController menuController = new MenuController();

        /* 20번 메뉴(마라깐쇼한라봉)는 판매 중지이고 주문된 적이 없다 */
        int result = menuController.removeMenu("20");
        System.out.println("삭제 결과: " + result);

        int noResult = menuController.removeMenu("99");
        System.out.println("없는 번호 삭제 결과: " + noResult);
    }
}