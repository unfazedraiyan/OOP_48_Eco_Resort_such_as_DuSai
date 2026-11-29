package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class RoomBookingController
{
    @javafx.fxml.FXML
    private ComboBox<String> reservationStatusCB;
    @javafx.fxml.FXML
    private TextField numberOfGuestsTF;
    @javafx.fxml.FXML
    private DatePicker checkInDP;
    @javafx.fxml.FXML
    private DatePicker checkOutDP;
    @javafx.fxml.FXML
    private TextField bookingIdTF;
    @javafx.fxml.FXML
    private TextField roomNumberTF;
    @javafx.fxml.FXML
    private TextField guestIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> paymentStatusCB;

    @javafx.fxml.FXML
    public void initialize() {
        paymentStatusCB.getItems().addAll(
                "Pending", "Paid"
        );

        reservationStatusCB.getItems().addAll(
                "Confirmed", "Pending", "Cancelled"
        );

        paymentStatusCB.setValue("Pending");
        reservationStatusCB.setValue("Confirmed");
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent)throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("GuestDashboard.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource())
                .getScene().getWindow();

        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void bookRoomButtonOA(ActionEvent actionEvent) {

        if (bookingIdTF.getText().isEmpty() ||
                guestIdTF.getText().isEmpty() ||
                roomNumberTF.getText().isEmpty() ||
                numberOfGuestsTF.getText().isEmpty() ||
                checkInDP.getValue() == null ||
                checkOutDP.getValue() == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill all the fields.");
            alert.show();

        } else {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Room Booking");
            alert.setContentText("Room booking completed successfully!");
            alert.show();
        }

    }
}