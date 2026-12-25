package com.example.db_pro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SessionDAO {

    public static void addSession(Session s, int coachUid, int departmentId) throws SQLException {
        String sql = """
        INSERT INTO session
        (sessionname, cap, realnum, datesess, coach_uid, department_id, moneys, tools, adresss)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getCapacity());
            ps.setInt(3, s.getRealNum());
            ps.setTimestamp(4, Timestamp.valueOf(s.getTime()));
            ps.setInt(5, coachUid);
            ps.setInt(6, departmentId);
            ps.setInt(7, s.getPrice());
            ps.setString(8, s.getTools());
            ps.setString(9, s.getAddress());

            ps.executeUpdate();
        }
    }

    public static void updateSession(Session s) throws SQLException {
        String sql = """
        UPDATE session
        SET sessionname=?, cap=?, realnum=?, datesess=?, moneys=?, tools=?, adresss=?
        WHERE sid=?
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getCapacity());
            ps.setInt(3, s.getRealNum());
            ps.setTimestamp(4, Timestamp.valueOf(s.getTime()));
            ps.setInt(5, s.getPrice());
            ps.setString(6, s.getTools());
            ps.setString(7, s.getAddress());
            ps.setInt(8, s.getId());

            ps.executeUpdate();
        }
    }

    public static void deleteSession(int sessionId) throws SQLException {
        String deleteFeedback = "DELETE FROM feedback WHERE session_sid=?";
        String deleteBooking = "DELETE FROM booking WHERE session_sid=?";
        String deleteSession = "DELETE FROM session WHERE sid=?";

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conn.prepareStatement(deleteFeedback)) {
                    ps.setInt(1, sessionId);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(deleteBooking)) {
                    ps.setInt(1, sessionId);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(deleteSession)) {
                    ps.setInt(1, sessionId);
                    int affected = ps.executeUpdate();
                    if (affected == 0) throw new SQLException("Session not found");
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public static List<Session> getAllSessions() throws SQLException {
        List<Session> list = new ArrayList<>();
        String sql = """
        SELECT s.sid, s.sessionname, s.datesess, s.cap, s.realnum,
               s.moneys, s.tools, s.adresss,
               c.firstname || ' ' || c.lastname AS coach_name
        FROM session s
        JOIN coach c ON s.coach_uid = c.uid
        ORDER BY s.sid
        """;

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Session(
                        rs.getInt("sid"),
                        rs.getString("sessionname"),
                        rs.getString("coach_name"),
                        rs.getTimestamp("datesess").toString(),
                        rs.getInt("cap"),
                        rs.getInt("realnum"),
                        rs.getInt("moneys"),
                        rs.getString("tools"),
                        rs.getString("adresss")
                ));
            }
        }
        return list;
    }

    public static Session getSessionById(int sid) throws SQLException {
        String sql = """
        SELECT s.sid, s.sessionname, s.datesess, s.cap, s.realnum,
               s.moneys, s.tools, s.adresss,
               c.firstname || ' ' || c.lastname AS coach_name
        FROM session s
        JOIN coach c ON s.coach_uid = c.uid
        WHERE s.sid=?
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Session(
                        rs.getInt("sid"),
                        rs.getString("sessionname"),
                        rs.getString("coach_name"),
                        rs.getTimestamp("datesess").toString(),
                        rs.getInt("cap"),
                        rs.getInt("realnum"),
                        rs.getInt("moneys"),
                        rs.getString("tools"),
                        rs.getString("adresss")
                );
            }
        }
        return null;
    }

    public static List<Session> searchSession(String keyword) throws SQLException {
        List<Session> list = new ArrayList<>();
        String sql = """
        SELECT s.sid, s.sessionname, s.datesess, s.cap, s.realnum,
               s.moneys, s.tools, s.adresss,
               c.firstname || ' ' || c.lastname AS coach_name
        FROM session s
        JOIN coach c ON s.coach_uid = c.uid
        WHERE CAST(s.sid AS TEXT) LIKE ? OR s.sessionname LIKE ? OR
              c.firstname || ' ' || c.lastname LIKE ? OR CAST(s.datesess AS TEXT) LIKE ?
        ORDER BY s.sid
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            ps.setString(4, like);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Session(
                        rs.getInt("sid"),
                        rs.getString("sessionname"),
                        rs.getString("coach_name"),
                        rs.getTimestamp("datesess").toString(),
                        rs.getInt("cap"),
                        rs.getInt("realnum"),
                        rs.getInt("moneys"),
                        rs.getString("tools"),
                        rs.getString("adresss")
                ));
            }
        }
        return list;
    }

    public static List<Session> getSessionsByCoach(int coachId) throws SQLException {
        List<Session> list = new ArrayList<>();
        String sql = """
        SELECT sid, sessionname, datesess, cap, realnum, moneys, tools, adresss
        FROM session
        WHERE coach_uid = ?
        ORDER BY sid
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, coachId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Session(
                        rs.getInt("sid"),
                        rs.getString("sessionname"),
                        "You",
                        rs.getTimestamp("datesess").toString(),
                        rs.getInt("cap"),
                        rs.getInt("realnum"),
                        rs.getInt("moneys"),
                        rs.getString("tools"),
                        rs.getString("adresss")
                ));
            }
        }
        return list;
    }

    public static void addCoachSession(Session s, int coachId) throws SQLException {
        String sql = """
        INSERT INTO session
        (sessionname, datesess, cap, realnum, coach_uid, moneys, tools, adresss)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setTimestamp(2, Timestamp.valueOf(s.getTime()));
            ps.setInt(3, s.getCapacity());
            ps.setInt(4, s.getRealNum());
            ps.setInt(5, coachId);
            ps.setInt(6, s.getPrice());
            ps.setString(7, s.getTools());
            ps.setString(8, s.getAddress());

            ps.executeUpdate();
        }
    }

    public static void updateCoachSession(Session s) throws SQLException {
        String sql = """
        UPDATE session
        SET sessionname=?, datesess=?, cap=?, moneys=?, tools=?, adresss=?
        WHERE sid=? AND coach_uid=?
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setTimestamp(2, Timestamp.valueOf(s.getTime()));
            ps.setInt(3, s.getCapacity());
            ps.setInt(4, s.getPrice());
            ps.setString(5, s.getTools());
            ps.setString(6, s.getAddress());
            ps.setInt(7, s.getId());
            ps.setInt(8, LoggedUser.coachId);

            ps.executeUpdate();
        }
    }

    public static void bookSession(int sessionId, int customerId) throws SQLException {
        String insertBooking = "INSERT INTO booking (session_sid, costumer_uid) VALUES (?, ?)";
        String updateSession = "UPDATE session SET realnum = realnum + 1 WHERE sid = ? AND realnum < cap";

        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(insertBooking);
                 PreparedStatement ps2 = con.prepareStatement(updateSession)) {

                ps2.setInt(1, sessionId);
                if (ps2.executeUpdate() != 1) throw new SQLException("Session is full or unavailable");
                try (PreparedStatement check = con.prepareStatement(
                        "SELECT 1 FROM booking WHERE session_sid = ? AND costumer_uid = ?")) {
                    check.setInt(1, sessionId);
                    check.setInt(2, customerId);
                    try (ResultSet rs = check.executeQuery()) {
                        if (rs.next()) throw new SQLException("Customer is already booked");
                    }
                }
                ps1.setInt(1, sessionId);
                ps1.setInt(2, customerId);
                ps1.executeUpdate();

                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public static void addFeedback(int sessionId, String comment) throws SQLException {
        String sql = "INSERT INTO feedback(session_id, comment) VALUES (?, ?)";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sessionId);
            ps.setString(2, comment);
            ps.executeUpdate();
        }
    }

    public static boolean isCustomerBooked(int sessionId, int customerId) throws SQLException {
        String sql = "SELECT 1 FROM booking WHERE session_sid = ? AND costumer_uid = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sessionId);
            ps.setInt(2, customerId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }

    public static void cancelBooking(int sessionId, int customerId) throws SQLException {
        String deleteBooking = "DELETE FROM booking WHERE session_sid = ? AND costumer_uid = ?";
        String updateSession = "UPDATE session SET realnum = realnum - 1 WHERE sid = ? AND realnum > 0";

        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(deleteBooking);
                 PreparedStatement ps2 = con.prepareStatement(updateSession)) {

                ps1.setInt(1, sessionId);
                ps1.setInt(2, customerId);
                if (ps1.executeUpdate() != 1) throw new SQLException("Booking not found");
                ps2.setInt(1, sessionId);
                if (ps2.executeUpdate() != 1) throw new SQLException("Invalid session occupancy");

                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public static List<Session> getSessionsByDepartment(String dtype, String dname) throws SQLException {
        List<Session> list = new ArrayList<>();
        String sql = """
        SELECT s.sid, s.sessionname, s.datesess, s.cap, s.realnum,
               s.moneys, s.tools, s.adresss,
               c.firstname || ' ' || c.lastname AS coach_name
        FROM session s
        JOIN deparment d ON s.department_id = d.idd
        JOIN coach c ON s.coach_uid = c.uid
        WHERE d.dtype = ? AND d.dname = ?
        """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dtype);
            ps.setString(2, dname);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Session(
                        rs.getInt("sid"),
                        rs.getString("sessionname"),
                        rs.getString("coach_name"),
                        rs.getTimestamp("datesess").toString(),
                        rs.getInt("cap"),
                        rs.getInt("realnum"),
                        rs.getInt("moneys"),
                        rs.getString("tools"),
                        rs.getString("adresss")
                ));
            }
        }
        return list;
    }
}
