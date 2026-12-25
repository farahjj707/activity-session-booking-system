package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class LoginController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Button btnSignin;

    @FXML
    private Button btnSignup;

    @FXML
    private Label Forgetpassword;

    @FXML
    private Label labelErrorEmail;

    @FXML
    private Label labelErrorPass;

    // Database credentials
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456";

    @FXML
    public void initialize() {
        txtEmail.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.length() > 254) txtEmail.setText(oldText);
        });

        txtPassword.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.contains(" ")) txtPassword.setText(oldText);
        });
    }

    private Connection connectDB() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            showAlert("Driver Error", "PostgreSQL driver not found!");
            return null;
        } catch (SQLException e) {
            showAlert("Database Error", "Cannot connect to the database!\n" + e.getMessage());
            return null;
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    void onSignInClick(ActionEvent event) {
        String email = txtEmail.getText().trim();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Input Error", "Please enter email and password.");
            return;
        }

        try (Connection con = connectDB()) {
            if (con == null) return;

            // ✅ Admin login
            Admin admin = getAdmin(con, email, password);
            if (admin != null) {
                LoggedAdmin.setAdmin(admin); // store logged admin
                openScene("/adminh.fxml", event);
                return;
            }

            // ✅ Coach login
            Integer coachId = getCoachId(con, email, password);
            if (coachId != null) {
                LoggedUser.coachId = coachId;
                openScene("/coachhome.fxml", event);
                return;
            }

            // ✅ Costumer login
            Integer customerId = getCustomerId(con, email, password);
            if (customerId != null) {
                LoggedCustomer.setId(customerId);
                LoggedCustomer.setName(email);
                openScene("/user.fxml", event);
                return;
            }


            showAlert("Login Failed", "Email or password is incorrect.");

        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage());
        }
    }

    // ------------------------- HELPERS -------------------------

    // Check generic user (costumer)
    private boolean checkUser(Connection con, String table, String email, String password) throws SQLException {
        String sql = "SELECT * FROM " + table + " WHERE email=? AND p=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Get admin object from DB
    private Admin getAdmin(Connection con, String email, String password) throws SQLException {
        String sql = "SELECT * FROM admin WHERE email=? AND p=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Admin admin = new Admin();
                    admin.setUid(rs.getInt("uid"));
                    admin.setName(rs.getString("firstname"));
                    admin.setPhone(rs.getString("phone"));
                    admin.setEmail(rs.getString("email"));
                    admin.setPassword(rs.getString("p"));
                    admin.setLocation(rs.getString("adress"));
                    admin.setGender(rs.getString("gender"));
                    admin.setBd(rs.getDate("bd"));
                    return admin;
                }
            }
        }
        return null;
    }

    // Get coach id from DB
    private Integer getCoachId(Connection con, String email, String password) throws SQLException {
        String sql = "SELECT uid FROM coach WHERE email=? AND p=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("uid");
            }
        }
        return null;
    }

    // Open new scene
    private void openScene(String fxmlFile, ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showAlert("Error", "Cannot open " + fxmlFile);
        }
    }
    private Integer getCustomerId(Connection con, String email, String password) throws SQLException {
        String sql = "SELECT uid FROM costumer WHERE email=? AND p=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("uid");
            }
        }
        return null;
    }
    @FXML
    void onSignUpClick(ActionEvent event) throws IOException {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/SignUp.fxml"));
        Parent root = loader.load();

        Stage signUpStage = new Stage();
        signUpStage.setTitle("Sign Up");
        signUpStage.setScene(new Scene(root));


        signUpStage.initModality(Modality.APPLICATION_MODAL);


        signUpStage.setOnCloseRequest(e -> {
            signUpStage.close();
        });

        signUpStage.show();
    }



    public void onForgotPasswordClick(javafx.scene.input.MouseEvent mouseEvent) throws IOException {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/forgetPass.fxml"));
        Parent root = loader.load();

        Stage PassStage = new Stage();
        PassStage.setTitle("forget Password");
        PassStage.setScene(new Scene(root));


        PassStage.initModality(Modality.APPLICATION_MODAL);


        PassStage.setOnCloseRequest(e -> {
            PassStage.close();
        });

        PassStage.show();
    }


}