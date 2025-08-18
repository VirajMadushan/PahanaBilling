package com.pahanabilling.service;

import com.pahanabilling.dao.ItemDAO;
import com.pahanabilling.model.Item;

import java.util.List;
import java.util.Optional;

public class ItemService {
    private final ItemDAO dao;
    public ItemService(ItemDAO dao) { this.dao = dao; }

    public int add(Item i) {
        if (i.getItemName()==null || i.getItemName().isBlank())
            throw new IllegalArgumentException("Item name is required");
        if (i.getPrice()==null || i.getPrice().signum()<0)
            throw new IllegalArgumentException("Price must be >= 0");
        if (i.getQuantity()<0)
            throw new IllegalArgumentException("Quantity must be >= 0");
        return dao.create(i);
    }

    public boolean update(Item i) { return dao.update(i); }
    public boolean delete(int id) { return dao.delete(id); }
    public Optional<Item> get(int id) { return dao.getById(id); }
    public List<Item> list() { return dao.listAll(); }
}
