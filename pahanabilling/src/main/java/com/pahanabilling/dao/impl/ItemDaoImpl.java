package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.ItemDAO;
import com.pahanabilling.model.Item;
import com.pahanabilling.util.DBUtil;

import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class ItemDaoImpl implements ItemDAO {
    @Override
    public int create(Item i) {
        String sql = "INSERT INTO item(item_name, price, quantity) VALUES(?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getItemName());
            ps.setBigDecimal(2, i.getPrice());
            ps.setInt(3, i.getQuantity());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { return rs.next() ? rs.getInt(1) : 0; }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean update(Item i) {
        String sql = "UPDATE item SET item_name=?, price=?, quantity=? WHERE item_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, i.getItemName());
            ps.setBigDecimal(2, i.getPrice());
            ps.setInt(3, i.getQuantity());
            ps.setInt(4, i.getItemId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean delete(int itemId) {
        String sql = "DELETE FROM item WHERE item_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<Item> getById(int itemId) {
        String sql = "SELECT item_id, item_name, price, quantity FROM item WHERE item_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }

    @Override
    public List<Item> listAll() {
        String sql = "SELECT item_id, item_name, price, quantity FROM item ORDER BY item_id DESC";
        List<Item> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    private Item map(ResultSet rs) throws SQLException {
        return new Item(
            rs.getInt("item_id"),
            rs.getString("item_name"),
            rs.getBigDecimal("price"),
            rs.getInt("quantity")
        );
    }
}