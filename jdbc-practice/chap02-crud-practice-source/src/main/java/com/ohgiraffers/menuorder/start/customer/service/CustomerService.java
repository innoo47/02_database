package com.ohgiraffers.menuorder.start.customer.service;

import com.ohgiraffers.menuorder.start.customer.dto.Customer;
import com.ohgiraffers.menuorder.start.customer.repository.CustomerRepository;

import static common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class CustomerService {

    private CustomerRepository customerRepository = new CustomerRepository();

    public List<Customer> findCustomersByName(String customerName) {
        try (Connection con = getConnection()) {
            return customerRepository.findByName(con, customerName);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}