package com.library.main;
import com.library.gui.DashboardFrame;


import com.library.util.DatabaseConnection;

public class Main {

    public static void main(String[] args) {
        new DashboardFrame();
        DatabaseConnection.getConnection();
    }
}

