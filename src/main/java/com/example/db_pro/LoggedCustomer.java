package com.example.db_pro;

public class LoggedCustomer {
    private static int id;
    private static String name;



    public static int getId() {
        return id;
    }

    public static void setId(int id) {
        LoggedCustomer.id = id;
    }

    public static String getName() {
        return name;
    }

    public static void setName(String name) {
        LoggedCustomer.name = name;
    }
}