package com.ohgiraffers.section04.repository;

import java.util.List;

/* 콘솔에 출력하는 내용(View). chap03-crud 조회 예제와 같은 출력이 나온다 */
public class Application {

    public static void main(String[] args) {

        MenuController menuController = new MenuController();

        List<Menu> menus = menuController.findAllMenus();
        System.out.println("전체 메뉴 수: " + menus.size());

        System.out.println("1번 메뉴: " + menuController.findMenu("1"));
        System.out.println("99번 메뉴: " + menuController.findMenu("99"));

        int result = menuController.registMenu(new Menu("봉골레청국장", 12000, 4, "Y"));
        System.out.println("등록 결과: " + result);
        System.out.println("등록 뒤 메뉴 수: " + menuController.findAllMenus().size());
    }
}