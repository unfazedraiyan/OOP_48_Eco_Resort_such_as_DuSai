package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class PaymentController
{
    @javafx.fxml.FXML
    private TableColumn<Payment, Double> amountTC;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodCB;
    @javafx.fxml.FXML
    private TableView<Payment> paymentTable;
    @javafx.fxml.FXML
    private TextField paymentIdTF;
    @javafx.fxml.FXML
    private TextField bookingIdTF;
    @javafx.fxml.FXML
    private DatePicker paymentDateDP;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentIdTC;
    @javafx.fxml.FXML
    private TextField amountTF;
    @javafx.fxml.FXML
    private TextField guestIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> paymentStatusCB;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentStatusTC;

    @javafx.fxml.FXML
    public void initialize() {
        paymentMethodCB.getItems().addAll(
                "Cash",
                "Card",
                "Bank Transfer",
                "Mobile Banking"
        );

        paymentStatusCB.getItems().addAll(
                "Pending",
                "Paid",
                "Failed"
        );

        paymentIdTC.setCellValueFactory(
                new PropertyValueFactory<>("paymentId"));

        amountTC.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        paymentStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("paymentStatus"));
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
    public void makePaymentButtonOA(ActionEvent actionEvent) {
    }
}