package com.pahanabilling.dao;

import com.pahanabilling.model.Customer;
import java.util.*;

public interface CustomerDAO {
    int create(Customer c);
    boolean update(Customer c);
    boolean delete(int customerId);
    Optional<Customer> getById(int customerId);
    Optional<Customer> getByAccountNo(String accountNo);
    List<Customer> listAll();
}