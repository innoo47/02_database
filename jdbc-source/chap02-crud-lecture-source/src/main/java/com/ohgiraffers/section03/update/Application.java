package com.ohgiraffers.section03.update;

public class Application {

    public static void main(String[] args) {

        MenuController menuController = new MenuController();

        /* 1번 메뉴(열무김치라떼 4500원)의 가격을 바꾼다 */
        int result = menuController.modifyMenu(new Menu(1, "열무김치라떼", 5000));
        System.out.println("수정 결과: " + result);

        /* 없는 메뉴 번호면 바뀐 행이 없어 0이 돌아온다(오류가 아니다) */
        int noResult = menuController.modifyMenu(new Menu(99, "없는메뉴", 1000));
        System.out.println("없는 번호 수정 결과: " + noResult);
    }
}