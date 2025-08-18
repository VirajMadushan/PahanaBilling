package com.pahanabilling.service.impl;

import com.pahanabilling.dao.BillDAO;
import com.pahanabilling.model.Bill;
import com.pahanabilling.model.Customer;
import com.pahanabilling.service.BillingService;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class BillingServiceImpl implements BillingService {

    private final BillDAO billDao;

    public BillingServiceImpl(BillDAO billDao) {
        this.billDao = Objects.requireNonNull(billDao);
    }

    @Override
    public BigDecimal calculate(int units, BigDecimal unitRate) {
        if (units < 0) throw new IllegalArgumentException("Units must be >= 0");
        if (unitRate == null) throw new IllegalArgumentException("Rate required");
        return unitRate.multiply(BigDecimal.valueOf(units)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    @Override
    public String generateBillId(String accountNo) {
        String acc = (accountNo == null ? "ACC" : accountNo.replaceAll("[^A-Za-z0-9]", "").toUpperCase());
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        return acc + "-" + date;
    }

    @Override
    public void saveBill(Bill bill) {
        billDao.save(bill);
    }

    @Override
    public void exportBillText(Bill bill, Customer customer) {
        try {
            Path dir = Paths.get(System.getProperty("user.home"), "pahanabilling", "invoices");
            Files.createDirectories(dir);
            Path file = dir.resolve("invoice-" + bill.getBillId() + ".txt");
            String body = "PahanaBilling Invoice\n"
                    + "Bill ID : " + bill.getBillId() + "\n"
                    + "Account : " + bill.getCustomerAccountNo() + (customer != null ? " ("+customer.getName()+")" : "") + "\n"
                    + "Units   : " + bill.getUnits() + "\n"
                    + "Total   : " + bill.getTotalAmount() + "\n"
                    + "Created : " + bill.getCreatedAt() + "\n";
            Files.write(file, body.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ignored) { /* optional feature; ignore errors */ }
    }
}
