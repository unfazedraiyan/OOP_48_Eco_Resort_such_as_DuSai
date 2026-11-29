package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class ActivitiesController
{
    @javafx.fxml.FXML
    private TableColumn<Activity, Double> priceTC;
    @javafx.fxml.FXML
    private ComboBox<String> activityNameCB;
    @javafx.fxml.FXML
    private TextField participantsTF;
    @javafx.fxml.FXML
    private TableColumn<Activity, String> activityNameTC;
    @javafx.fxml.FXML
    private TextField priceTF;
    @javafx.fxml.FXML
    private DatePicker bookingDateDP;
    @javafx.fxml.FXML
    private TableView<Activity> activityTable;
    @javafx.fxml.FXML
    private TableColumn<Activity, Integer> activityIdTC;
    @javafx.fxml.FXML
    private ComboBox<String> bookingStatusCB;
    @javafx.fxml.FXML
    private TextField activityIdTF;
    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        activityIdTC.setCellValueFactory(
                new PropertyValueFactory<>("activityId"));

        activityNameTC.setCellValueFactory(
                new PropertyValueFactory<>("activityName"));

        priceTC.setCellValueFactory(
                new PropertyValueFactory<>("price"));

        activityNameCB.getItems().addAll(
                "Swimming",
                "Cycling",
                "Fishing",
                "Boating",
                "Nature Walk"
        );

        bookingStatusCB.getItems().addAll(
                "Pending",
                "Confirmed",
                "Cancelled"
        );
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent)throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("GuestDashboard.fxml"));

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = new Stage();
        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void bookActivityButtonOA(ActionEvent actionEvent) {
    }
}