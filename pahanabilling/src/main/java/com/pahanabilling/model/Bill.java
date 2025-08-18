package com.pahanabilling.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Bill {
    private String billId;                // e.g. ACC-20250817-103012
    private String customerAccountNo;     // e.g. C000123
    private int units;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;

    public Bill() {}

    public Bill(String billId, String customerAccountNo, int units,
                BigDecimal totalAmount, LocalDateTime createdAt) {
        this.billId = billId;
        this.customerAccountNo = customerAccountNo;
        this.units = units;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
    }

    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId; }

    public String getCustomerAccountNo() { return customerAccountNo; }
    public void setCustomerAccountNo(String customerAccountNo) { this.customerAccountNo = customerAccountNo; }

    public int getUnits() { return units; }
    public void setUnits(int units) { this.units = units; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
