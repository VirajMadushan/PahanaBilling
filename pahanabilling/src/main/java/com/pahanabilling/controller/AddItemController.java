package com.pahanabilling.controller;

import com.pahanabilling.dao.impl.ItemDaoImpl;
import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/items/save")
public class AddItemController extends HttpServlet {
    private final ItemService service = new ItemService(new ItemDaoImpl());

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String idStr = req.getParameter("item_id");
            String name  = req.getParameter("item_name");
            BigDecimal price = new BigDecimal(req.getParameter("price"));
            int qty = Integer.parseInt(req.getParameter("quantity"));

            Item i = new Item(idStr==null||idStr.isBlank()?0:Integer.parseInt(idStr), name, price, qty);

            if (i.getItemId() == 0) service.add(i);
            else service.update(i);

            resp.sendRedirect(req.getContextPath()+"/items"); // list page
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }
}
