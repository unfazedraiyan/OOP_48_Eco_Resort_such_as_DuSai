package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class ReservationManagementController
{
    @javafx.fxml.FXML
    private TableColumn<Reservation, LocalDate>  checkInTC;
    @javafx.fxml.FXML
    private ComboBox<String>  reservationStatusCB;
    @javafx.fxml.FXML
    private TableView<Reservation> reservationTable;
    @javafx.fxml.FXML
    private DatePicker checkInDP;
    @javafx.fxml.FXML
    private DatePicker checkOutDP;
    @javafx.fxml.FXML
    private TableColumn<Reservation, String> guestIdTC;
    @javafx.fxml.FXML
    private TextField guestIdTF;
    @javafx.fxml.FXML
    private ComboBox<String>  paymentStatusCB;
    @javafx.fxml.FXML
    private TableColumn<Reservation,LocalDate> checkOutTC;
    @javafx.fxml.FXML
    private TableColumn<Reservation, String> reservationStatusTC;
    @javafx.fxml.FXML
    private TextField numberOfGuestsTF;
    @javafx.fxml.FXML
    private TextField bookingIdTF;
    @javafx.fxml.FXML
    private TableColumn<Reservation, String> roomNumberTC;
    @javafx.fxml.FXML
    private TextField roomNumberTF;
    @javafx.fxml.FXML
    private TableColumn<Reservation, String> bookingIdTC;

    @javafx.fxml.FXML
    public void initialize() {
        paymentStatusCB.getItems().addAll("Pending", "Paid", "Failed");

        reservationStatusCB.getItems().addAll(
                "Confirmed", "Pending", "Cancelled", "Completed"
        );

        bookingIdTC.setCellValueFactory(new PropertyValueFactory<>("bookingId"));

        guestIdTC.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getGuest().getGuestId()
                ));

        roomNumberTC.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getRoom().getRoomNumber()
                ));

        checkInTC.setCellValueFactory(new PropertyValueFactory<>("checkInDate"));
        checkOutTC.setCellValueFactory(new PropertyValueFactory<>("checkOutDate"));

        reservationStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("reservationStatus")
        );
    }

    @javafx.fxml.FXML
    public void updateReservationButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("ReservationOfficerDashboard.fxml"));

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = new Stage();
        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void addReservationButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void cancelReservationButtonOA(ActionEvent actionEvent) {
    }
}