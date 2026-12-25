package com.example.db_pro;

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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class adminSessController {

    @FXML private ImageView imageView;
    @FXML private Button reportsiss, addsess, sarchsess, delete, update, toadminhome;

    @FXML private TableView<Session> tableView;
    @FXML private TableColumn<Session, Boolean> selectColumn;
    @FXML private TableColumn<Session, Integer> idColumn;
    @FXML private TableColumn<Session, String> nameColumn;
    @FXML private TableColumn<Session, String> coachColumn;
    @FXML private TableColumn<Session, String> timeColumn;
    @FXML private TableColumn<Session, Integer> capacityColumn;
    @FXML private TableColumn<Session, Integer> realColumn;

    private ObservableList<Session> sessionList = FXCollections.observableArrayList();
    private Session selectedSession = null;

    @FXML
    public void initialize() {
        setupColumns();
        loadSessions();
    }

    private void setupColumns() {
        selectColumn.setCellValueFactory(cellData ->
                cellData.getValue().selectedProperty());

        selectColumn.setCellFactory(CheckBoxTableCell.forTableColumn(selectColumn));
        selectColumn.setEditable(true);
        tableView.setEditable(true);

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        coachColumn.setCellValueFactory(new PropertyValueFactory<>("coachName"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        capacityColumn.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        realColumn.setCellValueFactory(new PropertyValueFactory<>("realNum"));
    }


    private void loadSessions() {
        try {
            sessionList.setAll(SessionDAO.getAllSessions());
            tableView.setItems(sessionList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void addSess(ActionEvent event) throws IOException {
        openPOP(event, null);
    }

    @FXML
    public void updateSess(ActionEvent event) throws IOException {

        Session selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.WARNING,
                    "Select session to update").show();
            return;
        }


        FXMLLoader loader = new FXMLLoader(getClass().getResource("/popsess.fxml"));
        Parent root = loader.load();

        popSessController controller = loader.getController();
        controller.setSession(selected);
        controller.setAdminController(this);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();
    }


    @FXML
    public void deleteSess(ActionEvent event) {
        try {
            Session selected = tableView.getSelectionModel().getSelectedItem();

            if (selected == null) {
                new Alert(Alert.AlertType.WARNING, "Select session to delete").show();
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "Are you sure you want to delete this session?\nThis will also delete related feedback and bookings.",
                    ButtonType.YES, ButtonType.NO);
            confirm.setHeaderText("Confirm Delete");
            confirm.showAndWait().ifPresent(btn -> {
                if (btn == ButtonType.YES) {
                    try {
                        SessionDAO.deleteSession(selected.getId());
                        sessionList.remove(selected);
                        new Alert(Alert.AlertType.INFORMATION, "Session deleted successfully").show();
                    } catch (SQLException e) {
                        e.printStackTrace();
                        new Alert(Alert.AlertType.ERROR, "Cannot delete session:\n" + e.getMessage()).show();
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error deleting session:\n" + e.getMessage()).show();
        }
    }




    @FXML
    public void searchSess(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Search Session");
        dialog.setHeaderText("Search by Name, Coach, ID, or Time");
        dialog.setContentText("Enter keyword:");
        dialog.showAndWait().ifPresent(keyword -> {
            try {
                sessionList.setAll(SessionDAO.searchSession(keyword));
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    @FXML
    public void generateReport(ActionEvent event) {
        System.out.println("Report coming soon...");
    }

    @FXML
    public void goBackHome(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/adminh.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    private void openPOP(ActionEvent event, Session session) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/popsess.fxml"));

        Parent root = loader.load();
        popSessController controller = loader.getController();
        controller.setSession(session);
        controller.setAdminController(this);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void refreshTable() {
        loadSessions();
    }
}



