package com.ohgiraffers.section01.select;

import java.util.List;

/* 콘솔에 출력하는 내용(View) */
public class Application {

    public static void main(String[] args) {

        MenuController menuController = new MenuController();

        List<Menu> menus = menuController.findAllMenus();
        for (Menu menu : menus) {
            System.out.println(menu);
        }
        System.out.println("전체 메뉴 수: " + menus.size());

        /* 콘솔에서 입력받은 값은 문자열이다. 여기서는 입력한 값을 문자열로 적어 둔다 */
        System.out.println("1번 메뉴: " + menuController.findMenu("1"));
        System.out.println("99번 메뉴: " + menuController.findMenu("99"));
    }
}