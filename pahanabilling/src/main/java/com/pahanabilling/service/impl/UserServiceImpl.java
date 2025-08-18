package com.pahanabilling.service.impl;

import com.pahanabilling.dao.UserDAO;
import com.pahanabilling.factory.DaoFactory;
import com.pahanabilling.service.UserService;

public class UserServiceImpl implements UserService {
    private final UserDAO userDAO = DaoFactory.userDAO();

    @Override
    public boolean login(String username, String password) {
        return userDAO.validateCredentials(username, password);
    }
}