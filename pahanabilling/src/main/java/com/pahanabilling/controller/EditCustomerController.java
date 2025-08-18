package com.pahanabilling.controller;

import com.pahanabilling.model.Customer;
import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/customer/edit")
public class EditCustomerController extends HttpServlet {
    private final CustomerService service = new CustomerServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // support /customer/edit?id=123
        String idStr = req.getParameter("id");
        if (idStr == null || idStr.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing id");
            return;
        }
        int id;
        try { id = Integer.parseInt(idStr); }
        catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid id");
            return;
        }

        Optional<Customer> maybe = service.getById(id);
        if (maybe.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Customer not found");
            return;
        }

        // Make sure JSP has the bean so the hidden field is filled
        req.setAttribute("customer", maybe.get());
        req.getRequestDispatcher("/customers.jsp").forward(req, resp); // your JSP currently holds the edit form
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Strong validation so parseInt never sees ""
        String idStr = req.getParameter("customer_id");
        if (idStr == null || idStr.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing customer_id");
            return;
        }

        int id;
        try { id = Integer.parseInt(idStr.trim()); }
        catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid customer_id");
            return;
        }

        // Optional: default units to 0 if left blank (browser 'required' can be bypassed)
        String unitsStr = req.getParameter("units");
        int units = 0;
        if (unitsStr != null && !unitsStr.isBlank()) {
            try { units = Integer.parseInt(unitsStr.trim()); }
            catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Units must be a number");
                return;
            }
        }

        Customer c = new Customer();
        c.setCustomerId(id);
        c.setAccountNo(nz(req.getParameter("account_no")));
        c.setName(nz(req.getParameter("name")));
        c.setAddress(nz(req.getParameter("address")));
        c.setPhone(nz(req.getParameter("phone")));
        c.setUnits(units);

        boolean ok = service.update(c);
        if (!ok) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Update failed");
            return;
        }

        // Success -> back to list
        resp.sendRedirect(req.getContextPath() + "/customers");
    }

    private static String nz(String s) { return s == null ? "" : s.trim(); }
}
