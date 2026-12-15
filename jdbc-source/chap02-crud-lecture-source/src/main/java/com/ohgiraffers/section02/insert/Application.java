package com.ohgiraffers.section02.insert;

/* 콘솔에 출력하는 내용(View) */
public class Application {

    public static void main(String[] args) {

        /* 입력받은 값들은 View가 DTO 하나에 담아 Controller에 넘긴다 */
        Menu menu = new Menu("봉골레청국장", 12000, 4, "Y");

        MenuController menuController = new MenuController();
        int result = menuController.registMenu(menu);

        System.out.println("등록 결과: " + result);
        /* insertMenu가 돌려받은 키를 menu에 넣어 두었다 */
        System.out.println("새 메뉴 번호: " + menu.getMenuCode());
    }
}