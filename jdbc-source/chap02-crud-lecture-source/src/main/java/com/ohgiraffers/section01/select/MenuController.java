package com.ohgiraffers.section01.select;

import java.util.List;

/*
 * controller 계층 : View(Application)와 Service 사이에서 요청을 받아 넘기는 계층
 * 1. View에서 받은 값을 확인하고, 필요하면 알맞은 타입으로 바꾼다(문자열 → 숫자)
 * 2. 알맞은 Service 메소드를 부른다
 * 3. Service가 돌려준 결과를 View에 그대로 돌려준다(출력은 View가 한다)
 * */
public class MenuController {

    private MenuService menuService = new MenuService();

    public List<Menu> findAllMenus() {
        return menuService.findAllMenus();
    }

    public Menu findMenu(String menuCode) {

        /* 숫자로 바꿀 수 없는 값이면 Service를 부르지 않고 「찾은 메뉴 없음(null)」을 돌려준다 */
        int code;
        try {
            code = Integer.parseInt(menuCode);
        } catch (NumberFormatException e) {
            return null;
        }
        return menuService.findMenu(code);
    }
}