package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class FeedbackComplaintController
{
    @javafx.fxml.FXML
    private DatePicker feedbackDateDP;
    @javafx.fxml.FXML
    private ComboBox<Integer> ratingCB;
    @javafx.fxml.FXML
    private ComboBox<String> feedbackTypeCB;
    @javafx.fxml.FXML
    private TextArea descriptionTA;
    @javafx.fxml.FXML
    private TextField feedbackIdTF;
    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        feedbackTypeCB.getItems().addAll(
                "Feedback",
                "Complaint"
        );

        ratingCB.getItems().addAll(
                1, 2, 3, 4, 5
        );
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitButtonOA(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("GuestDashboard.fxml"));

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = new Stage();
        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();
    }


}