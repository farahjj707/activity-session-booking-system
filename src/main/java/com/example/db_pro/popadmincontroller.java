package com.example.db_pro;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Date;

public class popadmincontroller {

    @FXML private TextField nameF, phoneF, emailF, passF, locationF;
    @FXML private RadioButton M, F;
    @FXML private DatePicker BD;
    @FXML private Button SAVEBTN;

    private Admin admin;

    // Set the admin to display in the pop-up
    public void setAdmin(Admin admin) {
        if (admin == null) return;
        this.admin = admin;

        nameF.setText(admin.getName());
        phoneF.setText(admin.getPhone());
        emailF.setText(admin.getEmail());
        passF.setText(admin.getPassword());
        locationF.setText(admin.getLocation());

        if (admin.getBd() != null) {
            BD.setValue(admin.getBd().toLocalDate());
        }

        if ("M".equals(admin.getGender())) M.setSelected(true);
        else F.setSelected(true);
    }

    @FXML
    void saveAdmin() {
        try {
            if (admin == null) throw new Exception("Admin not set!");

            // 1️⃣ Split full name into first and last
            String fullName = nameF.getText().trim();
            String firstName = "";
            String lastName = "";

            if (fullName.contains(" ")) {
                int index = fullName.lastIndexOf(" ");
                firstName = fullName.substring(0, index).trim();
                lastName = fullName.substring(index + 1).trim();
            } else {
                firstName = fullName; // no space, assign all to first name
                lastName = "";
            }

            // 2️⃣ Update admin object
            admin.setName(fullName);     // full name for display
            admin.setFirstName(firstName);
            admin.setLastName(lastName);
            admin.setPhone(phoneF.getText().trim());
            admin.setEmail(emailF.getText().trim());
            admin.setPassword(passF.getText());
            admin.setLocation(locationF.getText().trim());
            admin.setGender(M.isSelected() ? "M" : "F");

            if (BD.getValue() != null) {
                admin.setBd(Date.valueOf(BD.getValue()));
            }

            // 3️⃣ Update in database
            AdminDAO.updateAdmin(admin);

            // 4️⃣ Close the pop-up
            Stage stage = (Stage) SAVEBTN.getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error saving admin: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }
}
