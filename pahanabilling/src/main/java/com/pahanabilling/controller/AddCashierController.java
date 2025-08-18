package com.pahanabilling.controller;

import com.pahanabilling.factory.DaoFactory;
import com.pahanabilling.dao.BillDAO;
import com.pahanabilling.model.Bill;
import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.BillingService;
import com.pahanabilling.service.impl.CustomerServiceImpl;
import com.pahanabilling.service.impl.BillingServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@WebServlet({
        "/cashier/billing",
        "/cashier/bill/generate",
        "/cashier/bills",
        "/cashier/bill/details"
})
public class AddCashierController extends HttpServlet {

    private final CustomerService customerService = new CustomerServiceImpl();

    // ✅ BillingService now requires a DAO in the constructor
    private final BillDAO billDAO = DaoFactory.billDAO();
    private final BillingService billingService = new BillingServiceImpl(billDAO);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();
        switch (path) {
            case "/cashier/billing": {
                req.setAttribute("customers", customerService.listAll());
                req.getRequestDispatcher("/billing.jsp").forward(req, resp);
                break;
            }
            case "/cashier/bills": {
                req.setAttribute("bills", billDAO.listAll());
                req.getRequestDispatcher("/bills.jsp").forward(req, resp);
                break;
            }
            case "/cashier/bill/details": {
                // ✅ bill_id is a String now
                String id = req.getParameter("id");
                if (id == null || id.isBlank()) {
                    resp.sendRedirect(req.getContextPath() + "/cashier/bills?error=invalid_id");
                    return;
                }
                Optional<Bill> ob = billDAO.getById(id);
                if (ob.isPresent()) {
                    req.setAttribute("bill", ob.get());
                    req.getRequestDispatcher("/billDetails.jsp").forward(req, resp);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/cashier/bills?error=not_found");
                }
                break;
            }
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/cashier/bill/generate".equals(path)) {

            // ⚠️ IMPORTANT: with the new design we pass ACCOUNT NUMBER, not numeric customer id
            // Make sure your billing.jsp uses <select name="account_no">...</select>
            String accountNo = req.getParameter("account_no");  // e.g., C000123
            String unitsStr  = req.getParameter("units");
            String rateStr   = req.getParameter("unit_rate");

            if (accountNo == null || accountNo.isBlank()
                    || unitsStr == null || unitsStr.isBlank()
                    || rateStr == null || rateStr.isBlank()) {
                resp.sendRedirect(req.getContextPath() + "/cashier/billing?error=missing_fields");
                return;
            }

            int units = Integer.parseInt(unitsStr.trim());
            BigDecimal unitRate = new BigDecimal(rateStr.trim());

            // ✅ New service API
            String billId = billingService.generateBillId(accountNo);
            BigDecimal total = billingService.calculate(units, unitRate);

            Bill b = new Bill();
            b.setBillId(billId);
            b.setCustomerAccountNo(accountNo);
            b.setUnits(units);
            b.setTotalAmount(total);
            b.setCreatedAt(LocalDateTime.now());

            billingService.saveBill(b);   // persists through DAO

            resp.sendRedirect(req.getContextPath() + "/cashier/bill/details?id=" + billId);
        } else {
            resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }
}
