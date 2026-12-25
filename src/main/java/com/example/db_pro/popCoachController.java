package com.example.db_pro;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class popCoachController {
    private coachHomeController parent;

    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private TextField passwordField;
    @FXML private TextField locationField;
    @FXML private DatePicker birthdateField;
    @FXML private RadioButton femaleRadio;
    @FXML private RadioButton maleRadio;
    @FXML private ComboBox<String> coach_spec;
    @FXML private Button saveCoachBtn;

    private boolean isUpdateMode = false;
    private boolean isSearchMode = false;
    private int coachUid;

    @FXML
    public void initialize() {
        try {
            Map<Integer, String> deps = CoachDAO.getAllDepartments();
            coach_spec.setItems(FXCollections.observableArrayList(deps.values()));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void setCoachForUpdate(Coach c) {
        isUpdateMode = true;
        coachUid = c.getUid();
        nameField.setText(c.getFirstname() + " " + c.getLastname());

        phoneField.setText(c.getPhone());
        emailField.setText(c.getEmail());
        passwordField.setText(c.getPassword());
        locationField.setText(c.getAddress());
        birthdateField.setValue(c.getBd().toLocalDate());
        if ("F".equals(c.getGender())) femaleRadio.setSelected(true);
        else maleRadio.setSelected(true);
        coach_spec.getSelectionModel().select(c.getCoachSpeciality() - 1);
    }
    public void setParent(coachHomeController c) {
        this.parent = c;
    }

    public void setSearchMode(String keyword) {
        isSearchMode = true;
        nameField.setText(keyword);
        saveCoachBtn.setText("SEARCH");
    }

    @FXML
    void saveCoach() {
        try {
            // Parse name
            String fullName = nameField.getText().trim();
            String firstName = "", lastName = "";
            if (fullName.contains(" ")) {
                String[] parts = fullName.split("\\s+", 2);
                firstName = parts[0];
                lastName = parts[1];
            } else firstName = fullName;

            String phone = phoneField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String address = locationField.getText();
            String gender = femaleRadio.isSelected() ? "F" : "M";
            java.sql.Date bd = java.sql.Date.valueOf(birthdateField.getValue());
            int spec = coach_spec.getSelectionModel().getSelectedIndex() + 1;

            Coach c = new Coach(firstName, lastName, bd, email, phone, address, password, gender, spec);

            if (isUpdateMode) {
                c.setUid(coachUid);
                CoachDAO.updateCoach(c); // ✅ update DB
                LoggedUser.setCoach(c);   // update the static logged coach
            } else {
                CoachDAO.insertCoach(c);
            }

            ((Stage) saveCoachBtn.getScene().getWindow()).close();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }



}

