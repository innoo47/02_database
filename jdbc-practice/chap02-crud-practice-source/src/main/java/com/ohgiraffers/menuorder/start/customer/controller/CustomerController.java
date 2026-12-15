package com.ohgiraffers.menuorder.start.customer.controller;

import com.ohgiraffers.menuorder.start.customer.dto.Customer;
import com.ohgiraffers.menuorder.start.customer.service.CustomerService;

import java.util.ArrayList;
import java.util.List;

public class CustomerController {

    private CustomerService customerService = new CustomerService();

    public List<Customer> findCustomersByName(String customerName) {

        /* 이름을 입력하지 않았으면 Service를 부르지 않고 빈 목록을 돌려준다 */
        if (customerName.isBlank()) {
            return new ArrayList<>();
        }
        return customerService.findCustomersByName(customerName);
    }
}