package com.example.db_pro;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class EducationController {
    @FXML private Label mathlabel ;
//    @FXML private Label langlabel ;
//    @FXML private Label relglabel ;
//
    // @FXML private Button MathBtn;
//    @FXML private Button LangBtn;
//    @FXML private Button RelgBtn ;
//
//    @FXML private Button BeforeBtn ;













    private Stage stage;
    private Scene scene;
    private Parent root;


    @FXML
    void openMathPage(ActionEvent event) throws IOException {
        System.out.println("Math button clicked!");

        openUserPage(event, "education", "Math");
    }


    @FXML
    void openLangPage(ActionEvent event) throws IOException {
        System.out.println("Button lang clicked!");
        openUserPage(event, "education", "Language");
    }

    // === زر الثقافة الدينية ===
    @FXML
    void openRelPage(ActionEvent event) throws IOException {
        System.out.println("Button Religion clicked!");
        openUserPage(event, "education", "Relgion");
    }

    // === زر الرجوع (Before) ===
    @FXML
    void goBack(ActionEvent event) throws IOException {

        root = FXMLLoader.load(getClass().getResource("/user.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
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
}