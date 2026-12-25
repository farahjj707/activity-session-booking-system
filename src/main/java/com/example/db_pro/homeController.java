package com.example.db_pro;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.animation.FadeTransition;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.event.ActionEvent;

import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.util.Objects;

public class homeController {

    @FXML private Label educationLabel;
    @FXML private Label artLabel;
    @FXML private Label sportLabel;
    @FXML private Label outdoorsLabel;

    @FXML private ImageView educationIcon;
    @FXML private ImageView artIcon;
    @FXML private ImageView sportIcon;
    @FXML private ImageView outdoorsIcon;

    private void fade(Label label, boolean show) {
        FadeTransition ft = new FadeTransition(Duration.millis(300), label);
        if (show) {
            label.setVisible(true);
            ft.setFromValue(0);
            ft.setToValue(1);
        } else {
            ft.setFromValue(1);
            ft.setToValue(0);
            ft.setOnFinished(e -> label.setVisible(false));
        }
        ft.play();
    }

    // Hover actions
    @FXML void showEducationLabel() { fade(educationLabel, true); }
    @FXML void hideEducationLabel() { fade(educationLabel, false); }

    @FXML void showArtLabel() { fade(artLabel, true); }
    @FXML void hideArtLabel() { fade(artLabel, false); }

    @FXML void showSportLabel() { fade(sportLabel, true); }
    @FXML void hideSportLabel() { fade(sportLabel, false); }

    @FXML void showOutdoorsLabel() { fade(outdoorsLabel, true); }
    @FXML void hideOutdoorsLabel() { fade(outdoorsLabel, false); }



    @FXML
    private void openEducationPage(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/education.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }




    @FXML
    private void openArtPage(MouseEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Art.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void openSportPage(MouseEvent event) throws IOException {

        System.out.println("Sport icon clicked!");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Sport.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void openOutdoorsPage(MouseEvent event) throws IOException {

        System.out.println("Outdoors icon clicked!");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/OutDoors.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }
    @FXML
    private void AboutMeAction(ActionEvent event) throws IOException{
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/aboutMeCust.fxml"));
        Parent root = loader.load();

        aboutMeCustController controller = loader.getController();
        Customer c = CustomerDAO.getCustomerById(LoggedCustomer.getId());
        controller.setCust(c);


        Stage aboutmeStage = new Stage();
        aboutmeStage.setTitle("About me");
        aboutmeStage.setScene(new Scene(root));


        aboutmeStage.initModality(Modality.APPLICATION_MODAL);


        aboutmeStage.setOnCloseRequest(e -> {
            aboutmeStage.close();
        });

        aboutmeStage.show();
    }

}