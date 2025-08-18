package com.pahanabilling.controller;

import com.pahanabilling.dao.BillDAO;
import com.pahanabilling.dao.impl.BillDaoImpl;
import com.pahanabilling.model.Bill;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/bills"})
public class BillListController extends HttpServlet {
    private final BillDAO billDao = new BillDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Bill> bills = billDao.listAll();
        req.setAttribute("bills", bills);
        req.getRequestDispatcher("/bills.jsp").forward(req, resp);
    }
}
