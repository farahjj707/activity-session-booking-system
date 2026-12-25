package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException ;


public class forgetPasswordController {
    @FXML private TextField phoneField;
    @FXML private TextField emailField; // email
    @FXML private TextField newPass;
    @FXML private TextField confPass;
    @FXML private Button change;
    @FXML private Label label1;
    @FXML private Label label2;

    private String role;   // CUSTOMER / COACH / ADMIN
    private int userId;



//    @FXML
//    private Integer customerId = null;

    @FXML
    public void initialize() {
        hidePasswordFields();
    }

    private void hidePasswordFields() {
        newPass.setVisible(false);
        newPass.setManaged(false);
        confPass.setVisible(false);
        confPass.setManaged(false);
        change.setVisible(false);
        change.setManaged(false);
        label1.setVisible(false);
        label2.setVisible(false);
    }

    private void showPasswordFields() {
        newPass.setVisible(true);
        newPass.setManaged(true);
        confPass.setVisible(true);
        confPass.setManaged(true);
        change.setVisible(true);
        change.setManaged(true);
        label1.setVisible(true);
        label2.setVisible(true);
    }

    @FXML
    private void VerifyAction(ActionEvent event ) {

        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (email.isEmpty() || phone.isEmpty()) {
            alert("Please fill all fields");
            return;
        }

        // 1️⃣ Customer
        Integer custId = CustomerDAO.verifyEmailPhone(email, phone);
        if (custId == null) {
            alert("No Customer found with this email and phone");

            return;  // Exit early to prevent the NPE
        }
        // int id = custId.intValue();
        if (custId != null) {
            role = "CUSTOMER";
            userId = custId;
            showPasswordFields();
            return;
        }

        // 2️⃣ Coach
        Integer coachId = CoachDAO.verifyEmailPhone(email, phone);
        if (coachId != null) {
            role = "COACH";
            userId = coachId;
            showPasswordFields();
            return;
        }

        // 3️⃣ Admin
        Integer adminId = AdminDAO.verifyEmailPhone(email, phone);
        if (adminId != null) {
            role = "ADMIN";
            userId = adminId;
            showPasswordFields();
            return;
        }

        alert("No user found with this email and phone");
    }


//    @FXML
//    void changeAction(ActionEvent event ) {
//        String pass1 = newPass.getText();
//        String pass2 = confPass.getText();
//
//        if (!pass1.equals(pass2)) {
//            alert("Passwords do not match");
//            return;
//        }
//
//        CustomerDAO.updatePassword(customerId, pass1);
//        alert("Password updated successfully ✅");
//
//        ((Stage) change.getScene().getWindow()).close();
//    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }

    @FXML
    void changeAction(ActionEvent event) throws IOException {

        String newPassword = newPass.getText();
        String confirmPassword = confPass.getText();

        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            alert("Enter new password");
            return;
        }
        if (!newPassword.equals(confirmPassword)) {
            alert("Passwords do not match");
            return;
        }
        try {

            switch (role) {
                case "CUSTOMER" -> CustomerDAO.updatePassword(userId, newPassword);
                case "COACH" -> CoachDAO.updatePassword(userId, newPassword);
                case "ADMIN" -> AdminDAO.updatePassword(userId, newPassword);
            }

            alert("Password updated successfully");

            ((Stage) change.getScene().getWindow()).close();
        }catch (Exception e ){
            alert("Error updating password. Please try again.");
            e.printStackTrace();
        }
    }



}