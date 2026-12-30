package com.serviceflow.test;

import com.serviceflow.dao.UserDAO;

public class DBTest {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        dao.getAllUsers();

    }
}