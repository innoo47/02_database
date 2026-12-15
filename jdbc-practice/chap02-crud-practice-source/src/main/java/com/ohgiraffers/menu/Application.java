package com.ohgiraffers.menu;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        MenuController menuController = new MenuController();

        List<Menu> menus = menuController.findMenusByCategory("12");
        for(Menu menu : menus) {
            System.out.println(menu);
        }
        System.out.println("메뉴 수 : " + menus.size());


        Menu insertMenu = new Menu("단팥크로플", 6500, 12, "Y");
        int result = menuController.registMenu(insertMenu);
        System.out.println("등록 결과 : " + result);


    }
}
