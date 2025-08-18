package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.BillDAO;
import com.pahanabilling.model.Bill;

import java.sql.*;
import java.util.*;

public class BillDaoImpl implements BillDAO {

    @Override
    public void save(Bill b) {
        String sql = "INSERT INTO bill (bill_id, account_no, units, total, created_at) VALUES (?,?,?,?,?)";
        try (Connection con = com.pahanabilling.util.DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, b.getBillId());
            ps.setString(2, b.getCustomerAccountNo());
            ps.setInt(3, b.getUnits());
            ps.setBigDecimal(4, b.getTotalAmount());
            ps.setTimestamp(5, Timestamp.valueOf(b.getCreatedAt()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Insert bill failed", e);
        }
    }

    @Override
    public List<Bill> listAll() {
        List<Bill> out = new ArrayList<>();
        String sql = "SELECT bill_id, account_no, units, total, created_at FROM bill ORDER BY created_at DESC";
        try (Connection con = com.pahanabilling.util.DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("List bills failed", e);
        }
    }

    @Override
    public Optional<Bill> getById(String billId) {
        String sql = "SELECT bill_id, account_no, units, total, created_at FROM bill WHERE bill_id=?";
        try (Connection con = com.pahanabilling.util.DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, billId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Get bill failed", e);
        }
    }

    private Bill map(ResultSet rs) throws SQLException {
        Bill b = new Bill();
        b.setBillId(rs.getString("bill_id"));
        b.setCustomerAccountNo(rs.getString("account_no"));
        b.setUnits(rs.getInt("units"));
        b.setTotalAmount(rs.getBigDecimal("total"));
        b.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return b;
    }
}
