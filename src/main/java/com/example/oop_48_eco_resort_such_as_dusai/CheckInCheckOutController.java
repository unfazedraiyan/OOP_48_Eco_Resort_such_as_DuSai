package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
public class CheckInCheckOutController
{
    @javafx.fxml.FXML
    private Button checkOutButton;
    @javafx.fxml.FXML
    private Button checkInButton;
    @javafx.fxml.FXML
    private DatePicker checkInDP;
    @javafx.fxml.FXML
    private DatePicker checkOutDP;
    @javafx.fxml.FXML
    private ComboBox<String> statusCB;
    @javafx.fxml.FXML
    private TextField bookingIdTF;
    @javafx.fxml.FXML
    private TextField roomNumberTF;
    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        statusCB.getItems().addAll("Checked In", "Checked Out");
    }

    @javafx.fxml.FXML
    public void checkInButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("GuestDashboard.fxml"));

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = new Stage();
        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void checkOutButtonOA(ActionEvent actionEvent) {
    }
}