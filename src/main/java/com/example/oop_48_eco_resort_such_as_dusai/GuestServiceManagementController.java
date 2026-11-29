package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class GuestServiceManagementController
{
    @javafx.fxml.FXML
    private TableColumn<ServiceRequest, String> serviceStatusTC;

    @javafx.fxml.FXML
    private TextField serviceIdTF;

    @javafx.fxml.FXML
    private TableColumn<ServiceRequest, String> guestIdTC;

    @javafx.fxml.FXML
    private DatePicker requestDateDP;

    @javafx.fxml.FXML
    private TableView<ServiceRequest> serviceTable;

    @javafx.fxml.FXML
    private TextArea descriptionTA;

    @javafx.fxml.FXML
    private TableColumn<ServiceRequest, String> serviceTypeTC;

    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    private TableColumn<ServiceRequest, LocalDate> requestDateTC;

    @javafx.fxml.FXML
    private ComboBox<String> serviceStatusCB;

    @javafx.fxml.FXML
    private TableColumn<ServiceRequest, String> serviceIdTC;

    @javafx.fxml.FXML
    private TableColumn<ServiceRequest, String> roomNumberTC;

    @javafx.fxml.FXML
    private TextField roomNumberTF;

    @javafx.fxml.FXML
    private ComboBox<String> serviceTypeCB;


    @javafx.fxml.FXML
    public void initialize() {

        serviceTypeCB.getItems().addAll(
                "Room Cleaning",
                "Laundry",
                "Room Service",
                "Maintenance",
                "Extra Bed"
        );

        serviceStatusCB.getItems().addAll(
                "Pending",
                "In Progress",
                "Completed",
                "Cancelled"
        );

        serviceIdTC.setCellValueFactory(
                new PropertyValueFactory<>("requestId"));

        guestIdTC.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getGuest().getGuestId()));

        serviceTypeTC.setCellValueFactory(
                new PropertyValueFactory<>("serviceType"));

        requestDateTC.setCellValueFactory(
                new PropertyValueFactory<>("requestDate"));

        serviceStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("requestStatus"));
    }


    @javafx.fxml.FXML
    public void updateServiceButtonOA(ActionEvent actionEvent) {
    }


    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }


    @javafx.fxml.FXML
    public void addServiceButtonOA(ActionEvent actionEvent) {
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
    public void deleteServiceButtonOA(ActionEvent actionEvent) {
    }
}
