package com.example.db_pro;

public class LoggedAdmin {

    private static Admin admin;

    public static void setAdmin(Admin a) {
        admin = a;
    }

    public static Admin getAdmin() {
        return admin;
    }
}
