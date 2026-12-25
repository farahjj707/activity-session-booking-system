package com.example.db_pro;

import java.sql.*;

public class AdminDAO {

    public static void updateAdmin(Admin admin) throws SQLException {
        String sql = "UPDATE admin SET firstname=?, lastname=?, phone=?, email=?, adress=?, p=?, gender=?, bd=? WHERE uid=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, admin.getFirstName());
            ps.setString(2, admin.getLastName());
            ps.setString(3, admin.getPhone());
            ps.setString(4, admin.getEmail());
            ps.setString(5, admin.getLocation()); // adress
            ps.setString(6, admin.getPassword()); // p
            ps.setString(7, admin.getGender());
            ps.setDate(8, admin.getBd());
            ps.setInt(9, admin.getUid());

            ps.executeUpdate();
        }
    }


    // Load admin by email
    public static Admin getAdminByEmail(Connection con, String email) throws SQLException {
        String sql = "SELECT * FROM admin WHERE email=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Admin admin = new Admin();
                admin.setUid(rs.getInt("uid"));
                admin.setName(rs.getString("firstname") + " " + rs.getString("lastname"));
                admin.setPhone(rs.getString("phone"));
                admin.setEmail(rs.getString("email"));
                admin.setPassword(rs.getString("p"));
                admin.setLocation(rs.getString("adress"));
                admin.setGender(rs.getString("gender"));
                admin.setBd(rs.getDate("bd"));
                return admin;
            }
        }
        return null;
    }
    public static Integer verifyEmailPhone(String email, String phone) {
        String sql = "SELECT uid FROM admin WHERE email=? AND phone=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, phone);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("uid"); // customer exists
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public static void insert(Admin a) throws SQLException {
        String sql = """
        INSERT INTO admin (firstname, lastname, bd, email, phone, adress, p, gender)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
    """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getFirstName());
            ps.setString(2, a.getLastName());
            ps.setDate(3, a.getBd());
            ps.setString(4, a.getEmail());
            ps.setString(5, a.getPhone());
            ps.setString(6, a.getLocation());
            ps.setString(7, a.getPassword());
            ps.setString(8, a.getGender());

            ps.executeUpdate();
        }
    }

    public static void updatePassword(int uid, String newPass) {
        String sql = "UPDATE costumer SET p=? WHERE uid=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newPass);
            ps.setInt(2, uid);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

