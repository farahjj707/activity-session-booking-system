package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

public class SignUpController {

    @FXML private RadioButton customerRB;
    @FXML
    private RadioButton coachRB;
    @FXML private RadioButton adminRB;
    @FXML private RadioButton maleRB;
    @FXML private RadioButton femaleRB;
    @FXML private TextField secretCodeField;
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private DatePicker birthDate;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextField addressField;
    @FXML private PasswordField passTxt;
    @FXML
    private ComboBox<String> SpecCombo;


    @FXML
    public void initialize(){
        ToggleGroup userTypeGroup = new ToggleGroup();
        customerRB.setToggleGroup(userTypeGroup);
        coachRB.setToggleGroup(userTypeGroup);
        adminRB.setToggleGroup(userTypeGroup);

        secretCodeField.setVisible(false);
        SpecCombo.setVisible(false);


        ToggleGroup genderGroup = new ToggleGroup();
        maleRB.setToggleGroup(genderGroup);
        femaleRB.setToggleGroup(genderGroup);

        customerRB.setOnAction(e -> {
            secretCodeField.setVisible(false);
            SpecCombo.setVisible(false);
        });

        coachRB.setOnAction(e -> {
            secretCodeField.setVisible(true);
            SpecCombo.setVisible(true);
            loadSpecialties();
        });
        adminRB.setOnAction(e -> {
            secretCodeField.setVisible(true);
            SpecCombo.setVisible(false);
        });
    }

    private void showSecretField() {
        secretCodeField.setVisible(true);

    }
    private void hideSecretField() {
        secretCodeField.setVisible(false);

    }

    private void loadSpecialties() {
        try {
            SpecCombo.getItems().clear();
            CoachDAO.getAllDepartments().forEach(
                    (id, name) -> SpecCombo.getItems().add(id + ":" + name)
            );
        } catch (SQLException e) {
            showAlert("Error", "Failed to load specialties");
        }
    }


    @FXML
    private void SignUpAction(ActionEvent event) {

        String first = firstNameField.getText();
        String last = lastNameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String address = addressField.getText();
        String password = passTxt.getText();

        if (first.isEmpty() || last.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            showAlert("Error", "Please fill all required fields");
            return;
        }

        String gender;
        if (maleRB.isSelected()) gender = "M";
        else if (femaleRB.isSelected()) gender = "F";
        else {
            showAlert("Error", "Please select gender");
            return;
        }

        try {

            if (customerRB.isSelected()) {

                Customer c = new Customer(first, last,
                        birthDate.getValue() != null ? birthDate.getValue() : null,
                        email, phone, address,password ,  gender);

                if (CustomerDAO.insert(c))
                    showAlert("Success", "Customer registered successfully");

            } else if (coachRB.isSelected()) {

                if (!secretCodeField.getText().equals("444")) {
                    showAlert("Error", "Invalid coach code");
                    return;
                }

                if (SpecCombo.getValue() == null) {
                    showAlert("Error", "Please select coach specialty");
                    return;
                }

                int speciality = Integer.parseInt(SpecCombo.getValue().split(":")[0]);

                Coach coach = new Coach(
                        0, first, last,
                        java.sql.Date.valueOf(birthDate.getValue()),
                        email, phone, address,
                        password, gender, speciality
                );

                CoachDAO.insertCoach(coach);
                showAlert("Success", "Coach registered successfully");

            } else if (adminRB.isSelected()) {

                if (!secretCodeField.getText().equals("555")) {
                    showAlert("Error", "Invalid admin code");
                    return;
                }

                Admin a = new Admin(first, last,
                        birthDate.getValue() != null ? Date.valueOf(birthDate.getValue().toString()) : null,
                        email, phone, address,password, gender);

                AdminDAO.insert(a);
                showAlert("Success", "Admin registered successfully");


            } else {
                showAlert("Error", "Please select user type");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error", e.getMessage());
        }
    }



    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }



}
