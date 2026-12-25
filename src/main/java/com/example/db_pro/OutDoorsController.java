package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class OutDoorsController {

    @FXML private Label horseLabel;
    @FXML private Label hikeLabel;
    @FXML private Label oldLabel;

    @FXML private Button horseBtn;
    @FXML private Button hikeBtn;
    @FXML private Button oldBtn;

    @FXML private Button beforeBtn;

    private Stage stage;
    private Scene scene;
    private Parent root;


    @FXML
    void openHorsePage(ActionEvent event) throws IOException {
        openUserPage(event, "outdoors", "Horse Riding");
    }


    @FXML
    void openHikePage(ActionEvent event) throws IOException {
        openUserPage(event, "outdoors", "Hiking");
    }


    @FXML
    void openOldPage(ActionEvent event) throws IOException {
        openUserPage(event, "outdoors", "Old City Tours");
    }


    private void openUserPage(ActionEvent event, String dtype, String dname) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/home.fxml"));
        Parent root = loader.load();

        userController ctrl = loader.getController();
        ctrl.setCategory(dtype, dname);

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    void goBack(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/user.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}

