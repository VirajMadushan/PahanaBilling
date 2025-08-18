package com.pahanabilling.controller;

import com.pahanabilling.dao.BillDAO;
import com.pahanabilling.dao.impl.BillDaoImpl;
import com.pahanabilling.model.Bill;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/bill/details")
public class BillDetailsController extends HttpServlet {
    private final BillDAO billDao = new BillDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id == null || id.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/bills");
            return;
        }
        Optional<Bill> billOpt = billDao.getById(id);
        if (!billOpt.isPresent()) {
            resp.sendRedirect(req.getContextPath() + "/bills?error=notfound");
            return;
        }
        req.setAttribute("bill", billOpt.get());
        req.getRequestDispatcher("/billDetails.jsp").forward(req, resp);
    }
}
