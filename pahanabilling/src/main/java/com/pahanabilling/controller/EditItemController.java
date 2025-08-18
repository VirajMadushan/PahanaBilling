package com.pahanabilling.controller;

import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;
import com.pahanabilling.service.impl.ItemServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Optional;

@WebServlet("/item/edit")
public class EditItemController extends HttpServlet {
    private final ItemServiceImpl service = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/items");
            return;
        }
        int id = Integer.parseInt(idStr);
        Optional<Item> itemOpt = service.getById(id);
        if (!itemOpt.isPresent()) {
            resp.sendRedirect(req.getContextPath() + "/items?error=notfound");
            return;
        }
        req.setAttribute("item", itemOpt.get());
        req.getRequestDispatcher("/editItem.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Item i = new Item(0, null, null, 0);
        i.setItemId(Integer.parseInt(req.getParameter("item_id")));
        i.setItemName(req.getParameter("item_name"));
        i.setPrice(new BigDecimal(req.getParameter("price")));
        i.setQuantity(Integer.parseInt(req.getParameter("quantity")));
        service.update(i);
        resp.sendRedirect(req.getContextPath() + "/items?success=updated");
    }
}
