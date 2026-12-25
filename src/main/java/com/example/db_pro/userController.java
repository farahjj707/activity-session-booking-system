package com.example.db_pro;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.event.ActionEvent;
import java.io.IOException;
import java.sql.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static com.example.db_pro.SessionDAO.getAllSessions;


public class userController {

    public Label dep_name;
    @FXML private Button searchCoach;
    @FXML private Button searchDate;
    @FXML private Button addComm;
    @FXML private Button book;
    @FXML private Button before;

    @FXML private TableView<Session> tableUser;

    @FXML private TableColumn<Session, Boolean> selectCol;
    @FXML private TableColumn<Session, String> nameCol;
    @FXML private TableColumn<Session, String> toolCol;
    @FXML private TableColumn<Session, String> addressCol;
    @FXML private TableColumn<Session, String> timeCol;
    @FXML private TableColumn<Session, String> coachCol;
    @FXML private TableColumn<Session, Integer> seatsCol;
    @FXML private TableColumn<Session, Integer> priceCol;

    @FXML private TextArea feedBackText;
    private String departmentType;
    private String departmentName;

    private ObservableList<Session> allSessions;


    @FXML
    private VBox feedbackBox;

    @FXML
    private Button feedbackbtn;





    private ObservableList<Session> sessionList = FXCollections.observableArrayList();



    @FXML
    public void initialize() {

        // checkbox column
        selectCol.setCellValueFactory(cellData ->
                cellData.getValue().selectedProperty()
        );

        selectCol.setCellFactory(tc -> new javafx.scene.control.cell.CheckBoxTableCell<>());

        // normal columns
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        toolCol.setCellValueFactory(new PropertyValueFactory<>("tools"));
        timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
        coachCol.setCellValueFactory(new PropertyValueFactory<>("coachName"));


        addressCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(cell.getValue().getAddress())
        );



        seatsCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleIntegerProperty(
                        cell.getValue().getCapacity() - cell.getValue().getRealNum()
                ).asObject()
        );

        priceCol.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleIntegerProperty(50).asObject()
        );
    }




    @FXML
    void searchCoach(ActionEvent event) {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Search Coach");
        dialog.setHeaderText("Search by coach name");
        dialog.setContentText("Enter coach name:");

        dialog.showAndWait().ifPresent(name -> {

            ObservableList<Session> filtered =
                    FXCollections.observableArrayList();

            for (Session s : allSessions) {
                if (s.getCoachName().toLowerCase()
                        .contains(name.toLowerCase())) {
                    filtered.add(s);
                }
            }

            tableUser.setItems(filtered);
        });
    }



    @FXML

    void searchDate(ActionEvent event) {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Search Date");
        dialog.setHeaderText("YYYY-MM-DD");
        dialog.setContentText("Enter date:");

        dialog.showAndWait().ifPresent(date -> {

            ObservableList<Session> filtered =
                    FXCollections.observableArrayList();

            for (Session s : allSessions) {
                if (s.getTime().startsWith(date)) {
                    filtered.add(s);
                }
            }

            tableUser.setItems(filtered);
        });
    }

    @FXML
    void addComm() {

        Session selected = tableUser.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select session first!");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Add Feedback");
        dialog.setHeaderText("Write your feedback");

        dialog.showAndWait().ifPresent(text -> {
            try {
                FeedBackDAO.addFeedback(
                        text,
                        5,
                        LoggedCustomer.getId(),
                        selected.getId()  //error here
                );

                showFeedbacks();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }


    private void showAlert(String title, String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }



    private void refreshSessionsTable() {
        try {
            List<Session> sessions = SessionDAO.getAllSessions();


            for (Session s : sessions) {
                s.priceProperty();
                s.setTools("");
                s.setAdress("");
            }

            tableUser.setItems(FXCollections.observableArrayList(sessions));

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database error while refreshing sessions!");
        }
    }
    @FXML
    void bookAction(ActionEvent event) {

        Session selectedSession =
                tableUser.getSelectionModel().getSelectedItem();

        if (selectedSession == null) {
            showAlert("Please select a session first!");
            return;
        }

        int customerId = LoggedCustomer.getId();

        try {
            boolean alreadyBooked =
                    SessionDAO.isCustomerBooked(
                            selectedSession.getId(),
                            customerId
                    );

            if (alreadyBooked) {

                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
                confirm.setTitle("Cancel Booking");
                confirm.setHeaderText("You are already booked");
                confirm.setContentText("Do you want to cancel this booking?");

                if (confirm.showAndWait().get() == ButtonType.OK) {

                    SessionDAO.cancelBooking(
                            selectedSession.getId(),
                            customerId
                    );

                    selectedSession.setRealNum(
                            selectedSession.getRealNum() - 1
                    );

                    tableUser.refresh();

                    showAlert(
                            "Cancelled",
                            "Booking cancelled successfully",
                            Alert.AlertType.INFORMATION
                    );
                }

            } else {

                if (selectedSession.getRealNum()
                        >= selectedSession.getCapacity()) {
                    showAlert("No available seats!");
                    return;
                }

                SessionDAO.bookSession(
                        selectedSession.getId(),
                        customerId
                );

                selectedSession.setRealNum(
                        selectedSession.getRealNum() + 1
                );

                tableUser.refresh();

                showAlert(
                        "Success",
                        "Session booked successfully!",
                        Alert.AlertType.INFORMATION
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Operation failed!");
        }
    }




    public void setCategory(String dtype, String dname) {
        this.departmentType = dtype;
        this.departmentName = dname;


        dep_name.setText(
                dtype.toUpperCase() + "  →  " + dname
        );
        try {
            allSessions = FXCollections.observableArrayList(
                    SessionDAO.getSessionsByDepartment(dtype, dname)
            );
            tableUser.setItems(allSessions);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    @FXML

    void goBack(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/user.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();


            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("FXML file not found! Education.fxml");
        }
    }

    @FXML
    void showFeedbacks() {

        Session selected = tableUser.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a session first!");
            return;
        }

        feedbackBox.getChildren().clear();

        try {
            List<FeedBack> feedbacks =
                    FeedBackDAO.getFeedbackBySession(selected.getId());

            for (FeedBack f : feedbacks) {
                Label lbl = new Label(
                        f.getText() + " ⭐" + f.getRate()
                );
                lbl.setWrapText(true);
                feedbackBox.getChildren().add(lbl);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setContentText(msg);
        a.show();
    }


}