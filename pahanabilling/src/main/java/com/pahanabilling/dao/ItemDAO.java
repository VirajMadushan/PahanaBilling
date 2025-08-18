package com.pahanabilling.dao;

import com.pahanabilling.model.Item;
import java.util.*;

public interface ItemDAO {
    int create(Item i);                  
    boolean update(Item i);
    boolean delete(int itemId);
    Optional<Item> getById(int itemId);
    List<Item> listAll();
}