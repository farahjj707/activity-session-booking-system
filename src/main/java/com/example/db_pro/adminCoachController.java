package com.example.db_pro;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class adminCoachController {

    @FXML private TableView<Coach> coachest;
    @FXML private TableColumn<Coach, Boolean> selectColumn;
    @FXML private TableColumn<Coach, Integer> idColumn;
    @FXML private TableColumn<Coach, String> nameColumn;
    @FXML private TableColumn<Coach, String> phoneColumn;
    @FXML private TableColumn<Coach, String> specColumn;
    @FXML private TextField searchField;

    private ObservableList<Coach> coachData;

    @FXML
    public void initialize() {
        loadCoaches();
    }

    public void loadCoaches() {
        try {
            List<Coach> coaches = CoachDAO.getAllCoaches();
            coachData = FXCollections.observableArrayList(coaches);

            idColumn.setCellValueFactory(cell -> cell.getValue().uidProperty().asObject());
            nameColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getFullName()));
            phoneColumn.setCellValueFactory(cell -> cell.getValue().phoneProperty());
            specColumn.setCellValueFactory(cell -> cell.getValue().coachSpecialityNameProperty());

            selectColumn.setCellValueFactory(cell -> new SimpleBooleanProperty(false));
            selectColumn.setCellFactory(CheckBoxTableCell.forTableColumn(selectColumn));

            coachest.setItems(coachData);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void addCoach(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/popcoach.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.showAndWait();
        loadCoaches(); // refresh after add
    }

    @FXML
    void updateCoach(ActionEvent event) throws IOException {
        Coach selected = coachest.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/popcoach.fxml"));
        Parent root = loader.load();
        popCoachController controller = loader.getController();
        controller.setCoachForUpdate(selected);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.showAndWait();
        loadCoaches(); // refresh after update
    }

    @FXML
    void deleteCoach(ActionEvent event) {
        List<Coach> selected = new ArrayList<>();
        for (Coach c : coachData) {
            if (coachest.getSelectionModel().getSelectedItems().contains(c)) {
                selected.add(c);
            }
        }
        try {
            for (Coach c : selected) {
                CoachDAO.deleteCoach(c.getUid());
                coachData.remove(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @FXML
    void searchCoach(ActionEvent event) {
        // Popup dialog to ask for search keyword
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Search Coach");
        dialog.setHeaderText("Search Coach by Name");
        dialog.setContentText("Enter first or last name:");

        // Show dialog and handle input
        dialog.showAndWait().ifPresent(keyword -> {
            try {
                List<Coach> result = CoachDAO.searchCoaches(keyword);
                coachData.setAll(result);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }


    @FXML
    void generateReport(ActionEvent event) {
        System.out.println("Generate Report clicked!");
    }

    @FXML
    void goBackHome(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/adminh.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}
