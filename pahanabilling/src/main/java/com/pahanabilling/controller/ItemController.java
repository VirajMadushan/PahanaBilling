package com.pahanabilling.controller;

import com.pahanabilling.service.ItemService;
import com.pahanabilling.service.impl.ItemServiceImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/items")
public class ItemController extends HttpServlet {
    private final ItemServiceImpl service = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("items", service.listAll());
        req.getRequestDispatcher("/items.jsp").forward(req, resp);
    }
}
