package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.stage.Stage;

import java.io.IOException;

public class PaymentInvoiceManagementController
{
    @javafx.fxml.FXML
    private TableColumn<Payment, Double> amountTC;
    @javafx.fxml.FXML
    private DatePicker invoiceDateDP;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentMethodTC;
    @javafx.fxml.FXML
    private TextField invoiceIdTF;
    @javafx.fxml.FXML
    private DatePicker paymentDateDP;
    @javafx.fxml.FXML
    private TextField invoiceBookingIdTF;
    @javafx.fxml.FXML
    private TextField amountTF;
    @javafx.fxml.FXML
    private TextField guestIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> paymentStatusCB;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodCB;
    @javafx.fxml.FXML
    private TableView<Payment> paymentTable;
    @javafx.fxml.FXML
    private TextField totalAmountTF;
    @javafx.fxml.FXML
    private TextField paymentIdTF;
    @javafx.fxml.FXML
    private TextField bookingIdTF;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentIdTC;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> bookingIdTC;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentStatusTC;

    @javafx.fxml.FXML
    public void initialize() {

        paymentMethodCB.getItems().addAll(
                "Cash", "Card", "Bank Transfer", "Mobile Banking"
        );

        paymentStatusCB.getItems().addAll(
                "Pending", "Paid", "Failed"
        );

        paymentIdTC.setCellValueFactory(
                new PropertyValueFactory<>("paymentId"));

        amountTC.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        paymentMethodTC.setCellValueFactory(
                new PropertyValueFactory<>("paymentMethod"));

        paymentStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("paymentStatus"));

        bookingIdTC.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getReservation().getBookingId()
                ));
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updatePaymentButtonOA(ActionEvent actionEvent) {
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
    public void addPaymentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void generateInvoiceButtonOA(ActionEvent actionEvent) {
    }
}
