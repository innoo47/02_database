package com.ohgiraffers.section04.repository;

import java.util.List;

/*
 * controller 계층: DB Chap06의 MenuController와 같다.
 * Repository가 JdbcTemplate으로 바뀌어도 Controller는 고칠 곳이 없다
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

    public int registMenu(Menu menu) {

        /* 이름이 비었거나 가격이 0 이하면 등록하지 않고 「등록된 행 없음(0)」을 돌려준다 */
        if (menu.getMenuName().isBlank() || menu.getMenuPrice() <= 0) {
            return 0;
        }
        return menuService.registMenu(menu);
    }
}