
package com.example.db_pro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class adminHomeController {

    @FXML
    private Button admininfo;

    @FXML
    private Button couchesa;

    @FXML
    private Button emaila;

    @FXML
    private Button sessiona;

    // ---------------------- BUTTON ACTIONS ---------------------- //

    @FXML
    void admininfoAction(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/popadmin.fxml"));
        Parent root = loader.load();

        popadmincontroller controller = loader.getController();
        controller.setAdmin(LoggedAdmin.getAdmin());

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();
    }


    @FXML
    private void couchesAction(ActionEvent event) {
        openPage("/admincoach.fxml", event);
    }

    @FXML
    private void emailAction(ActionEvent event) {
        openPage("/email.fxml", event);
    }

    @FXML
    private void sessionaAction(ActionEvent event) {
        openPage("/adminsession.fxml", event);
    }

    // ---------------------- OPEN FXML PAGE ---------------------- //

    private void openPage(String fxmlPath, ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            Stage stage = (Stage)((Button)event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}