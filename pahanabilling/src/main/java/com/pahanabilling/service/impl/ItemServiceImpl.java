package com.pahanabilling.service.impl;

import com.pahanabilling.dao.ItemDAO;
import com.pahanabilling.factory.DaoFactory;
import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;

import java.util.*;

public class ItemServiceImpl implements ItemService {
    private final ItemDAO dao = DaoFactory.itemDAO();

    public int create(Item i) { return dao.create(i); }
    public boolean update(Item i) { return dao.update(i); }
    public boolean delete(int id) { return dao.delete(id); }
    public Optional<Item> getById(int id) { return dao.getById(id); }
    public java.util.List<Item> listAll() { return dao.listAll(); }
}