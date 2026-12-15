package com.ohgiraffers.section01.autocommit;

import java.util.ArrayList;
import java.util.List;

/* 주문 하나(tbl_order 한 행)와 그 주문의 메뉴들 */
public class Order {

    private int orderCode;
    private int totalOrderPrice;
    private Integer customerCode;   // 비회원 주문은 null
    private List<OrderMenu> orderMenus = new ArrayList<>();

    public Order(Integer customerCode) {
        this.customerCode = customerCode;
    }

    public int getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(int orderCode) {
        this.orderCode = orderCode;
    }

    public int getTotalOrderPrice() {
        return totalOrderPrice;
    }

    public void setTotalOrderPrice(int totalOrderPrice) {
        this.totalOrderPrice = totalOrderPrice;
    }

    public Integer getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(Integer customerCode) {
        this.customerCode = customerCode;
    }

    public List<OrderMenu> getOrderMenus() {
        return orderMenus;
    }

    public void setOrderMenus(List<OrderMenu> orderMenus) {
        this.orderMenus = orderMenus;
    }
}