package com.pahanabilling.dao;

import com.pahanabilling.model.Bill;

import java.util.List;
import java.util.Optional;

public interface BillDAO {
    void save(Bill bill);
    List<Bill> listAll();
    Optional<Bill> getById(String billId);
}
