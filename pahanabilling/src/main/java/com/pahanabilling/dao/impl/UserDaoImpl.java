package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.UserDAO;
import com.pahanabilling.model.User;
import com.pahanabilling.util.DBUtil;

import java.sql.*;
import java.util.Optional;

public class UserDaoImpl implements UserDAO {
    @Override
    public Optional<User> findByUsername(String username) {
        String sql = "SELECT username, password, role FROM user WHERE username=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User(rs.getString(1), rs.getString(2), rs.getString(3));
                    return Optional.of(u);
                }
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }

    @Override
    public boolean validateCredentials(String username, String password) {
        String sql = "SELECT 1 FROM user WHERE username=? AND password=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password); // TODO: hash in production
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public boolean create(User user) {
        String sql = "INSERT INTO user(username, password, role) VALUES(?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}