package com.pahanabilling.service;

import com.pahanabilling.model.Bill;
import com.pahanabilling.model.Customer;

import java.math.BigDecimal;

public interface BillingService {
    /** Calculate total for the given units and unitRate. */
    BigDecimal calculate(int units, BigDecimal unitRate);

    /** Create a stable printable id like ACC-20250817-000123. */
    String generateBillId(String accountNo);

    /** Persist the bill using the DAO. */
    void saveBill(Bill bill);

    /** Optional – dump a simple .txt invoice if you want a file copy. */
    void exportBillText(Bill bill, Customer customer);
}
