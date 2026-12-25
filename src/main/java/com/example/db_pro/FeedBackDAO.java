package com.example.db_pro;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FeedBackDAO {
    public static List<FeedBack> getFeedbackBySession(int sid)
            throws SQLException {

        List<FeedBack> list = new ArrayList<>();

        String sql = """
        SELECT tfeed, rate
        FROM feedback
        WHERE session_sid = ?
    """;

        PreparedStatement ps = Database.getConnection().prepareStatement(sql);
        ps.setInt(1, sid);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new FeedBack(
                    rs.getString("tfeed"),
                    rs.getInt("rate")
            ));
        }

        return list;
    }
    public static void addFeedback(
            String text, int rate, int customerId, int sessionId)
            throws SQLException {

        String sql = """
        INSERT INTO feedback
        (tfeed, edate, rate, costumer_uid, session_sid)
        VALUES (?, now(), ?, ?, ?)
    """;

        PreparedStatement ps =
                Database.getConnection().prepareStatement(sql);

        ps.setString(1, text);
        ps.setInt(2, rate);
        ps.setInt(3, customerId);
        ps.setInt(4, sessionId);
        ps.executeUpdate();
    }


}

