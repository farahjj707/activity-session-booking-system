package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;

public class popSessController {

    @FXML private TextField nameField, timeField, capacityField;
    @FXML private TextField toolField, locationField, priceField;
    @FXML private ComboBox<String> departmentBox;
    @FXML private ComboBox<Coach> coachBox;
    @FXML private Button saveBtn;

    private Session session;
    private adminSessController adminController;
    private coachHomeController coachController;

    @FXML
    public void initialize() {
        departmentBox.getItems().addAll(
                "Math","Religion","Language","Fitness","Swimming","Football",
                "Horse Riding","Hiking","Old city Tours","Clay Work","Painting","Photography"
        );

        try {
            coachBox.getItems().addAll(CoachDAO.getAllCoaches());

            coachBox.setCellFactory(cb -> new ListCell<>() {
                @Override
                protected void updateItem(Coach c, boolean empty) {
                    super.updateItem(c, empty);
                    setText(empty || c == null ? "" :
                            c.getFirstname() + " " + c.getLastname());
                }
            });

            coachBox.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(Coach c, boolean empty) {
                    super.updateItem(c, empty);
                    setText(empty || c == null ? "" :
                            c.getFirstname() + " " + c.getLastname());
                }
            });

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setAdminController(adminSessController controller) {
        this.adminController = controller;
    }

    public void setCoachController(coachHomeController controller) {
        this.coachController = controller;
    }

    public void setSession(Session session) {
        this.session = session;
        if (session != null) {
            nameField.setText(session.getName());
            timeField.setText(session.getTime());
            capacityField.setText(String.valueOf(session.getCapacity()));
            locationField.setText(session.getAddress());
            priceField.setText(String.valueOf(session.getPrice()));
            toolField.setText(session.getTools());
        }
    }

    @FXML
    void saveClass(ActionEvent event) {
        try {
            String name = nameField.getText();
            String time = timeField.getText();
            int capacity = Integer.parseInt(capacityField.getText());
            String adress = locationField.getText();
            int money = Integer.parseInt(priceField.getText());
            String tools = toolField.getText();

            if (session == null) {
                // ADD NEW
                Session s = new Session();
                s.setName(name);
                s.setTime(time);
                s.setCapacity(capacity);
                s.setRealNum(0);
                s.setAdress(adress);
                s.setTools(tools);
                s.priceProperty().set(money);

                int deptId = mapDepartmentNameToId(departmentBox.getValue());

                Coach selectedCoach = coachBox.getValue();
                if (selectedCoach == null) {
                    showAlert("Missing Coach", "Please select a coach");
                    return;
                }

                int coachUid = selectedCoach.getUid();
                SessionDAO.addSession(s, coachUid, deptId);

                if (adminController != null) adminController.refreshTable();
                if (coachController != null) coachController.refreshTable();

            } else {
                // UPDATE
                session.setName(name);
                session.setTime(time);
                session.setCapacity(capacity);
                session.setAdress(adress);
                session.setTools(tools);
                session.priceProperty().set(money);

                SessionDAO.updateSession(session);
                if (adminController != null) adminController.refreshTable();
                if (coachController != null) coachController.refreshTable();
            }

            ((Stage) saveBtn.getScene().getWindow()).close();

        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numbers for capacity and price.");
        } catch (Exception e) {
            showAlert("Error", e.getMessage());
        }
    }

    private int mapDepartmentNameToId(String deptName) {
        if (deptName == null) return 0;
        return switch (deptName) {
            case "Football" -> 1;
            case "Old city Tours" -> 2;
            case "Painting" -> 3;
            case "Math" -> 4;
            case "Swimming" -> 5;
            case "Language" -> 6;
            case "Religion" -> 7;
            case "Clay Work" -> 8;
            case "Photography" -> 9;
            case "Fitness" -> 10;
            case "Horse Riding" -> 12;
            case "Hiking" -> 13;
            default -> 0;
        };
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}


