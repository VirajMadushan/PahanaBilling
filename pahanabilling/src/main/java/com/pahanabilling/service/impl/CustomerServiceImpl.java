package com.pahanabilling.service.impl;

import com.pahanabilling.dao.CustomerDAO;
import com.pahanabilling.factory.DaoFactory;
import com.pahanabilling.model.Customer;
import com.pahanabilling.service.CustomerService;

import java.util.*;

public class CustomerServiceImpl implements CustomerService {
    private final CustomerDAO dao = DaoFactory.customerDAO();

    public int create(Customer c) { return dao.create(c); }
    public boolean update(Customer c) { return dao.update(c); }
    public boolean delete(int id) { return dao.delete(id); }
    public Optional<Customer> getById(int id) { return dao.getById(id); }
    public Optional<Customer> getByAccountNo(String acc) { return dao.getByAccountNo(acc); }
    public java.util.List<Customer> listAll() { return dao.listAll(); }
}