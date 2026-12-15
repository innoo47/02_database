package com.ohgiraffers.menuorder.start.order.view;

import com.ohgiraffers.menuorder.start.customer.controller.CustomerController;
import com.ohgiraffers.menuorder.start.customer.dto.Customer;
import com.ohgiraffers.menuorder.start.menu.controller.MenuController;
import com.ohgiraffers.menuorder.start.menu.dto.Menu;
import com.ohgiraffers.menuorder.start.order.dto.Order;
import com.ohgiraffers.menuorder.start.order.dto.OrderMenu;

import java.util.List;
import java.util.Scanner;

/* 콘솔을 통해 입출력하는 내용(View) */
public class OrderView {

    private Scanner sc = new Scanner(System.in);
    private MenuController menuController = new MenuController();
    private CustomerController customerController = new CustomerController();

    public void run() {

        while (true) {
            System.out.println("===== 주문 콘솔 =====");
            System.out.println("1. 메뉴 보기");
            System.out.println("2. 주문하기");
            System.out.println("3. 회원 찾기");
            System.out.println("0. 종료");
            System.out.print("메뉴 선택 : ");
            int no = Integer.parseInt(sc.nextLine());

            switch (no) {
                case 1: showMenus(); break;
                case 2: placeOrder(); break;
                case 3: findCustomers(); break;
                case 0:
                    System.out.println("주문 콘솔을 종료합니다.");
                    return;
                default: System.out.println("없는 메뉴입니다.");
            }
        }
    }

    private void showMenus() {
        List<Menu> menus = menuController.findOrderableMenus();
        for (Menu menu : menus) {
            System.out.println(menu.getMenuCode() + ". " + menu.getMenuName() + " " + menu.getMenuPrice() + "원");
        }
    }

    private void placeOrder() {
        Order order = new Order();

        System.out.print("회원 번호 (비회원은 0) : ");
        int customerCode = Integer.parseInt(sc.nextLine());
        order.setCustomerCode(customerCode == 0 ? null : customerCode);

        while (true) {
            System.out.print("메뉴 번호 (0: 주문 끝) : ");
            int menuCode = Integer.parseInt(sc.nextLine());
            if (menuCode == 0) break;
            System.out.print("수량 : ");
            int orderAmount = Integer.parseInt(sc.nextLine());
            order.getOrderMenus().add(new OrderMenu(menuCode, orderAmount));
        }

        // TODO: OrderController의 placeOrder(order)로 주문을 등록하고 "주문 번호: N, 합계: N" 모양으로 출력한다
        System.out.println("주문 등록은 아직 만들지 않았습니다. 담은 메뉴: " + order.getOrderMenus().size() + "개");
    }

    private void findCustomers() {
        System.out.print("회원 이름 : ");
        String customerName = sc.nextLine();

        List<Customer> customers = customerController.findCustomersByName(customerName);
        for (Customer customer : customers) {
            System.out.println("회원 번호: " + customer.getCustomerCode()
                    + ", 이름: " + customer.getCustomerName()
                    + ", 등급: " + customer.getCustomerGrade());
        }
        System.out.println("회원 조회 결과: " + customers.size() + "건");
    }
}