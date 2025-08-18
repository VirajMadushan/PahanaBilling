package com.pahanabilling.dao;

import com.pahanabilling.model.User;
import java.util.Optional;

public interface UserDAO {
    Optional<User> findByUsername(String username);
    boolean validateCredentials(String username, String password);
    boolean create(User user);
}