package com.pahanabilling.service;

import com.pahanabilling.model.Customer;
import java.util.*;

public interface CustomerService {
    int create(Customer c);
    boolean update(Customer c);
    boolean delete(int customerId);
    Optional<Customer> getById(int id);
    Optional<Customer> getByAccountNo(String account);
    java.util.List<Customer> listAll();
}