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

public class ServiceRequestComplaintController
{
    @javafx.fxml.FXML
    private TextField requestIdTF;

    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    private ComboBox<String> serviceTypeCB;

    @javafx.fxml.FXML
    private ComboBox<String> requestStatusCB;

    @javafx.fxml.FXML
    private TextArea descriptionTA;

    @javafx.fxml.FXML
    private TextField complaintIdTF;

    @javafx.fxml.FXML
    private TextField complaintGuestIdTF;

    @javafx.fxml.FXML
    private DatePicker complaintDateDP;

    @javafx.fxml.FXML
    private ComboBox<String> complaintStatusCB;

    @javafx.fxml.FXML
    private TextArea complaintDescriptionTA;

    @javafx.fxml.FXML
    private TableView<Complaint> requestComplaintTable;

    @javafx.fxml.FXML
    private TableColumn<Complaint, String> recordIdTC;

    @javafx.fxml.FXML
    private TableColumn<Complaint, String> recordGuestIdTC;

    @javafx.fxml.FXML
    private TableColumn<Complaint, String> recordTypeTC;

    @javafx.fxml.FXML
    private TableColumn<Complaint, LocalDate> recordDateTC;

    @javafx.fxml.FXML
    private TableColumn<Complaint, String> recordStatusTC;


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

        complaintStatusCB.getItems().addAll(
                "Pending",
                "Under Review",
                "Resolved",
                "Rejected"
        );

        recordIdTC.setCellValueFactory(
                new PropertyValueFactory<>("complaintId"));

        recordGuestIdTC.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getGuest().getGuestId()));

        recordTypeTC.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        recordDateTC.setCellValueFactory(
                new PropertyValueFactory<>("submissionDate"));

        recordStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("complaintStatus"));
    }


    @javafx.fxml.FXML
    public void addButtonOA(ActionEvent actionEvent) {
    }


    @javafx.fxml.FXML
    public void updateButtonOA(ActionEvent actionEvent) {
    }


    @javafx.fxml.FXML
    public void deleteButtonOA(ActionEvent actionEvent) {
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
}
