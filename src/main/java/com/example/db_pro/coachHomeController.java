package com.example.db_pro;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;

import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class coachHomeController {

    @FXML private TableView<Session> table;
    @FXML private TableColumn<Session, Boolean> colSelect;
    @FXML private TableColumn<Session, Integer> colId;
    @FXML private TableColumn<Session, String> colName;
    @FXML private TableColumn<Session, String> colTime;
    @FXML private TableColumn<Session, String> colTools;
    @FXML private TableColumn<Session, Integer> colCap;
    @FXML private TableColumn<Session, Integer> colReal;
    @FXML private TextField searchField;

    private final ObservableList<Session> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colSelect.setCellValueFactory(c -> c.getValue().selectedProperty());
        colSelect.setCellFactory(CheckBoxTableCell.forTableColumn(colSelect));

        colId.setCellValueFactory(c -> c.getValue().idProperty().asObject());
        colName.setCellValueFactory(c -> c.getValue().nameProperty());
        colTime.setCellValueFactory(c -> c.getValue().timeProperty());
        colCap.setCellValueFactory(c -> c.getValue().capacityProperty().asObject());
        colReal.setCellValueFactory(c -> c.getValue().realNumProperty().asObject());
        colTools.setCellValueFactory(c -> c.getValue().toolsProperty());

        // 🔒 allow ONLY one selected
        table.getItems().addListener((ListChangeListener<Session>) change -> {
            while (change.next()) {
                if (change.wasUpdated()) {
                    for (Session s : table.getItems()) {
                        if (s.isSelected()) {
                            table.getItems().forEach(o -> {
                                if (o != s) o.setSelected(false);
                            });
                        }
                    }
                }
            }
        });

        refreshTable();
    }


    public void refreshTable() {
        try {
            data.setAll(SessionDAO.getSessionsByCoach(LoggedUser.coachId));
            table.setItems(data);
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }



    @FXML
    void onSearch(ActionEvent e) {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Search Session");
        dialog.setHeaderText("Search by session name");
        dialog.setContentText("Enter keyword:");

        dialog.showAndWait().ifPresent(keyword -> {

            if (keyword.isBlank()) {
                table.setItems(data);
                return;
            }

            ObservableList<Session> filtered = FXCollections.observableArrayList();

            for (Session s : data) {
                if (s.getName().toLowerCase().contains(keyword.toLowerCase())) {
                    filtered.add(s);
                }
            }

            table.setItems(filtered);
        });
    }


    @FXML
    private void onUpdate(ActionEvent event) {
        // Get the selected session
        Session selectedSession = table.getSelectionModel().getSelectedItem();

        if (selectedSession == null) {
            new Alert(Alert.AlertType.WARNING, "Select one session first").show();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/popsess.fxml"));
            Parent root = loader.load();

            popSessController controller = loader.getController();
            controller.setSession(selectedSession); // ✅ pass the actual session object
            controller.setCoachController(this); // pass coachHomeController

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error opening session popup").show();
        }
    }


    @FXML
    private void onAboutMe(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/popcoach.fxml"));
            Parent root = loader.load();

            popCoachController controller = loader.getController();
            controller.setCoachForUpdate(LoggedUser.getCoach()); // use the logged-in coach

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    void onEmail(ActionEvent e) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/email.fxml"));
            Stage stage = (Stage) table.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException ex) {
            showError(ex.getMessage());
        }
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
    }
}
