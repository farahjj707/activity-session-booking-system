package com.example.db_pro;

public class LoggedUser {

    public static int coachId;
    private static Coach coach;

    public static void setCoach(Coach c) {
        coach = c;
        coachId = c.getUid();
    }

    public static Coach getCoach() {
        return coach;
    }
}
