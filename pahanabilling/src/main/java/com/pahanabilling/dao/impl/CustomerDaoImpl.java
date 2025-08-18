package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.CustomerDAO;
import com.pahanabilling.model.Customer;
import com.pahanabilling.util.DBUtil;

import java.sql.*;
import java.util.*;

public class CustomerDaoImpl implements CustomerDAO {
    @Override
    public int create(Customer c) {
        String sql = "INSERT INTO customer(account_no, name, address, phone, units) VALUES(?,?,?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getAccountNo());
            ps.setString(2, c.getName());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getPhone());
            ps.setInt(5, c.getUnits());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { return rs.next() ? rs.getInt(1) : 0; }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean update(Customer c) {
        String sql = "UPDATE customer SET account_no=?, name=?, address=?, phone=?, units=? WHERE customer_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getAccountNo());
            ps.setString(2, c.getName());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getPhone());
            ps.setInt(5, c.getUnits());
            ps.setInt(6, c.getCustomerId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean delete(int customerId) {
        String sql = "DELETE FROM customer WHERE customer_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<Customer> getById(int customerId) {
        String sql = "SELECT customer_id, account_no, name, address, phone, units FROM customer WHERE customer_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Customer c = map(rs);
                    return Optional.of(c);
                }
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }

    @Override
    public Optional<Customer> getByAccountNo(String accountNo) {
        String sql = "SELECT customer_id, account_no, name, address, phone, units FROM customer WHERE account_no=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }

    @Override
    public List<Customer> listAll() {
        String sql = "SELECT customer_id, account_no, name, address, phone, units FROM customer ORDER BY customer_id DESC";
        List<Customer> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    private Customer map(ResultSet rs) throws SQLException {
        return new Customer(
            rs.getInt("customer_id"),
            rs.getString("account_no"),
            rs.getString("name"),
            rs.getString("address"),
            rs.getString("phone"),
            rs.getInt("units")
        );
    }
}