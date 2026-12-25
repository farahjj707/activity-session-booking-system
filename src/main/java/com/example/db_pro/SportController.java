package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class SportController {
    // @FXML private Label swimlabel ;
//    @FXML private Label fitlabel ;
//    @FXML private Label footlabel ;
//
    @FXML private Button swimBtn;
    @FXML private Button fitBtn;
    @FXML private Button footBtn ;

    @FXML private Button BeforeBtn ;













    private Stage stage;
    private Scene scene;
    private Parent root;


    @FXML
    void openFitPage(ActionEvent event) throws IOException {
        openUserPage(event, "sports", "Fitness");
    }


    @FXML
    void openFootPage(ActionEvent event) throws IOException {
        openUserPage(event, "sports", "Football");

    }


    @FXML
    void openSwimPage(ActionEvent event) throws IOException {
        openUserPage(event, "sports", "Swimming");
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