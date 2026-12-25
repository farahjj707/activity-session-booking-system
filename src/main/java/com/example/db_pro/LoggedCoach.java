package com.example.db_pro;

public class LoggedCoach {

    private static Coach C;

    public static void setCoach( Coach a) {
        C = a;
    }

    public static Coach getCoach() {
        return C;
    }
}
