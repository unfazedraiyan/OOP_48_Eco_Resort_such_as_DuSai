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

public class ServiceRequestController
{
    @javafx.fxml.FXML
    private DatePicker requestDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> requestStatusCB;
    @javafx.fxml.FXML
    private TextField requestIdTF;
    @javafx.fxml.FXML
    private TextField roomNumberTF;
    @javafx.fxml.FXML
    private ComboBox<String> serviceTypeCB;
    @javafx.fxml.FXML
    private TextArea descriptionTA;
    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        serviceTypeCB.getItems().addAll(
                "Room Cleaning",
                "Laundry",
                "Room Service",
                "Maintenance",
                "Extra Bed"
        );

        requestStatusCB.getItems().addAll(
                "Pending",
                "In Progress",
                "Completed",
                "Cancelled"
        );
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent)
            throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("GuestDashboard.fxml"));

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = new Stage();
        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void submitRequestButtonOA(ActionEvent actionEvent) {
    }
}