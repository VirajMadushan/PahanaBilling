package com.pahanabilling.controller;

import com.pahanabilling.dao.BillDAO;
import com.pahanabilling.dao.impl.BillDaoImpl;
import com.pahanabilling.model.Bill;
import com.pahanabilling.service.BillingService;
import com.pahanabilling.service.impl.BillingServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@WebServlet(urlPatterns = {"/bill/generate"})
public class GenerateBillController extends HttpServlet {

    private final BillDAO billDao = new BillDaoImpl();
    private final BillingService service = new BillingServiceImpl(billDao);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accountNo = req.getParameter("account_no");
        String unitsStr  = req.getParameter("units");
        String rateStr   = req.getParameter("unit_rate");

        if (accountNo == null || unitsStr == null || rateStr == null ||
            accountNo.isBlank() || unitsStr.isBlank() || rateStr.isBlank()) {
            req.setAttribute("error", "Customer, Units and Rate are required.");
            req.getRequestDispatcher("/billing").forward(req, resp);
            return;
        }

        int units = Integer.parseInt(unitsStr.trim());
        BigDecimal rate = new BigDecimal(rateStr.trim());

        String billId = service.generateBillId(accountNo);
        BigDecimal total = service.calculate(units, rate);

        Bill bill = new Bill();
        bill.setBillId(billId);
        bill.setCustomerAccountNo(accountNo);
        bill.setUnits(units);
        bill.setTotalAmount(total);
        bill.setCreatedAt(LocalDateTime.now());

        service.saveBill(bill);

        resp.sendRedirect(req.getContextPath() + "/bill/details?id=" + billId);
    }
}
