package com.ohgiraffers.menuorder.start.customer.repository;

import com.ohgiraffers.menuorder.start.customer.dto.Customer;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {

    /* 이름으로 회원을 찾는다 */
    public List<Customer> findByName(Connection con, String customerName) {

        String sql = "SELECT customer_code, customer_name, customer_grade FROM tbl_customer"
                + " WHERE customer_name = '" + customerName + "'"
                + " ORDER BY customer_code";
        List<Customer> customers = new ArrayList<>();

        try (Statement stmt = con.createStatement();
             ResultSet rset = stmt.executeQuery(sql)) {

            while (rset.next()) {
                Customer customer = new Customer();
                customer.setCustomerCode(rset.getString("customer_code"));
                customer.setCustomerName(rset.getString("customer_name"));
                customer.setCustomerGrade(rset.getString("customer_grade"));
                customers.add(customer);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return customers;
    }
}