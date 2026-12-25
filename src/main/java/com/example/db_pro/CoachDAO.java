package com.example.db_pro;

import java.sql.*;
import java.util.*;

public class CoachDAO {

    public static void insertCoach(Coach c) throws SQLException {
        String sql = "INSERT INTO coach(firstname, lastname, bd, email, phone, adress, p, gender, coach_speciality) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getFirstname());
            ps.setString(2, c.getLastname());
            ps.setDate(3, c.getBd());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getPhone());
            ps.setString(6, c.getAddress());
            ps.setString(7, c.getPassword());
            ps.setString(8, c.getGender());
            ps.setInt(9, c.getCoachSpeciality());
            ps.executeUpdate();
        }
    }

    public static void updateCoach(Coach c) throws SQLException {
        String sql = "UPDATE coach SET firstname=?, lastname=?, bd=?, email=?, phone=?, adress=?, p=?, gender=?, coach_speciality=? WHERE uid=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getFirstname());
            ps.setString(2, c.getLastname());
            ps.setDate(3, c.getBd());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getPhone());
            ps.setString(6, c.getAddress());
            ps.setString(7, c.getPassword());
            ps.setString(8, c.getGender());
            ps.setInt(9, c.getCoachSpeciality());
            ps.setInt(10, c.getUid());
            ps.executeUpdate();
        }
    }

    public static void deleteCoach(int uid) throws SQLException {
        String sql = "DELETE FROM coach WHERE uid=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, uid);
            ps.executeUpdate();
        }
    }

    public static List<Coach> getAllCoaches() throws SQLException {
        String sql = "SELECT c.*, d.dname FROM coach c LEFT JOIN deparment d ON c.coach_speciality=d.idd ORDER BY c.uid";
        List<Coach> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Coach c = new Coach(
                        rs.getInt("uid"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getDate("bd"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("adress"),
                        rs.getString("p"),
                        rs.getString("gender"),
                        rs.getInt("coach_speciality")
                );
                c.setCoachSpecialityName(rs.getString("dname"));
                list.add(c);
            }
        }
        return list;
    }

    public static List<Coach> searchCoaches(String keyword) throws SQLException {
        String sql = "SELECT c.*, d.dname FROM coach c LEFT JOIN deparment d ON c.coach_speciality=d.idd " +
                "WHERE LOWER(c.firstname) LIKE ? OR LOWER(c.lastname) LIKE ? OR c.phone LIKE ? ORDER BY c.uid";
        List<Coach> list = new ArrayList<>();
        String kw = "%" + keyword.toLowerCase() + "%";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Coach c = new Coach(
                            rs.getInt("uid"),
                            rs.getString("firstname"),
                            rs.getString("lastname"),
                            rs.getDate("bd"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("adress"),
                            rs.getString("p"),
                            rs.getString("gender"),
                            rs.getInt("coach_speciality")
                    );
                    c.setCoachSpecialityName(rs.getString("dname"));
                    list.add(c);
                }
            }
        }
        return list;
    }

    public static Map<Integer, String> getAllDepartments() throws SQLException {
        String sql = "SELECT idd, dname FROM deparment";
        Map<Integer, String> map = new HashMap<>();
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                map.put(rs.getInt("idd"), rs.getString("dname"));
            }
        }
        return map;
    }
    public static Coach getCoachById(int uid) throws SQLException {
        String sql = "SELECT * FROM coach WHERE uid=?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, uid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Coach(
                        rs.getInt("uid"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getDate("bd"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("p"),
                        rs.getString("gender"),
                        rs.getInt("coach_speciality")
                );
            }
        }
        return null;
    }
    public static Integer verifyEmailPhone(String email, String phone) {
        String sql = "SELECT uid FROM coach WHERE email=? AND phone=?";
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
    public static void updatePassword(int uid, String newPass) {
        String sql = "UPDATE coach SET p=? WHERE uid=?";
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




