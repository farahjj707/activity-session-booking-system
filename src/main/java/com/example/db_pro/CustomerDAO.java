package com.example.db_pro;

import java.sql.*;

public class CustomerDAO {

    public static boolean insert(Customer c) {

        String sql = "INSERT INTO costumer (firstname, lastname, bd, email, phone, adress, gender, p) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getFirstName());
            ps.setString(2, c.getLastName());

            if (c.getBirth() == null) {
                ps.setNull(3, java.sql.Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(c.getBirth()));

            }

            ps.setString(4, c.getEmail());
            ps.setString(5, c.getPhone());
            ps.setString(6, c.getAddress());
            ps.setString(7, c.getGender());
            ps.setString(8, c.getPassword());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    public static void updateCustomer(Customer customer) {
        String sql = "UPDATE costumer SET firstname=?, lastname=?, phone=?, email=?, adress=?, p=?, gender=?, bd=? WHERE uid=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getAddress()); // adress
            ps.setString(6, customer.getPassword()); // p
            ps.setString(7, customer.getGender());
            ps.setDate(8, Date.valueOf(customer.getBirth()));

            ps.setInt(9, customer.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Customer getCustomerById(int id) {
        String sql = "SELECT * FROM costumer WHERE uid = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer c = new Customer(
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getDate("bd") != null ? rs.getDate("bd").toLocalDate() : null,
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("adress"),
                        rs.getString("p"),
                        rs.getString("gender")
                );
                c.setId(rs.getInt("uid"));
                return c;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    public static Integer verifyEmailPhone(String email, String phone) {
        String sql = "SELECT uid FROM costumer WHERE email=? AND phone=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, phone);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("uid");
            } else {
                return null; // ← هذا طبيعي
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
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