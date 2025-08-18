package com.pahanabilling.factory;

import com.pahanabilling.dao.*;
import com.pahanabilling.dao.impl.*;

public final class DaoFactory {
    private DaoFactory() {}

    public static UserDAO userDAO() { return new UserDaoImpl(); }
    public static CustomerDAO customerDAO() { return new CustomerDaoImpl(); }
    public static ItemDAO itemDAO() { return new ItemDaoImpl(); }
    public static BillDAO billDAO() { return new BillDaoImpl(); }
}