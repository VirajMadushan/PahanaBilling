package com.pahanabilling.controller;

import com.pahanabilling.dao.CustomerDAO;
import com.pahanabilling.dao.impl.CustomerDaoImpl;
import com.pahanabilling.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/billing"})
public class BillingController extends HttpServlet {
    private final CustomerDAO customerDao = new CustomerDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Customer> customers = customerDao.listAll();
        req.setAttribute("customers", customers);
        req.getRequestDispatcher("/billing.jsp").forward(req, resp);
    }
}
