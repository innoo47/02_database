package com.ohgiraffers.menuorder.start.order.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/* 주문 하나(tbl_order 한 행)와 그 주문의 메뉴들 */
public class Order {

    private int orderCode;
    private Date orderDate;
    private int totalOrderPrice;
    private Integer customerCode;   // 비회원 주문은 null
    private List<OrderMenu> orderMenus = new ArrayList<>();

    public Order() {
    }

    public int getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(int orderCode) {
        this.orderCode = orderCode;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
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

    @Override
    public String toString() {
        return "Order{" +
                "orderCode=" + orderCode +
                ", orderDate=" + orderDate +
                ", totalOrderPrice=" + totalOrderPrice +
                ", customerCode=" + customerCode +
                ", orderMenus=" + orderMenus +
                '}';
    }
}