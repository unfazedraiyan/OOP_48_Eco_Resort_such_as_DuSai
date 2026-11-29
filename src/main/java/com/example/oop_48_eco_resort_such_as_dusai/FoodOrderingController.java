package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class FoodOrderingController
{
    @javafx.fxml.FXML
    private TableColumn<FoodOrder, String> foodItemTC;
    @javafx.fxml.FXML
    private DatePicker orderDateDP;
    @javafx.fxml.FXML
    private TableColumn<FoodOrder, String> orderStatusTC;
    @javafx.fxml.FXML
    private TextField guestIdTF;
    @javafx.fxml.FXML
    private TableView<FoodOrder> foodOrderTable;
    @javafx.fxml.FXML
    private ComboBox<String> foodItemCB;
    @javafx.fxml.FXML
    private ComboBox<String> orderStatusCB;
    @javafx.fxml.FXML
    private TextField orderIdTF;
    @javafx.fxml.FXML
    private TableColumn<FoodOrder, Double> totalPriceTC;
    @javafx.fxml.FXML
    private TextField totalPriceTF;
    @javafx.fxml.FXML
    private TableColumn<FoodOrder, Integer> orderIdTC;
    @javafx.fxml.FXML
    private TableColumn<FoodOrder, Integer> quantityTC;
    @javafx.fxml.FXML
    private TextField quantityTF;

    @javafx.fxml.FXML
    public void initialize() {

        foodItemCB.getItems().addAll(
                "Burger",
                "Pizza",
                "Sandwich",
                "Coffee",
                "Juice"
        );

        orderStatusCB.getItems().addAll(
                "Pending",
                "Preparing",
                "Delivered",
                "Cancelled"
        );

        orderIdTC.setCellValueFactory(
                new PropertyValueFactory<>("orderId"));

        totalPriceTC.setCellValueFactory(
                new PropertyValueFactory<>("totalAmount"));

        orderStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void placeOrderButtonOA(ActionEvent actionEvent) {

        if (orderIdTF.getText().isEmpty() ||
                guestIdTF.getText().isEmpty() ||
                foodItemCB.getValue() == null ||
                quantityTF.getText().isEmpty() ||
                totalPriceTF.getText().isEmpty() ||
                orderDateDP.getValue() == null ||
                orderStatusCB.getValue() == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill all the fields.");
            alert.show();

        } else {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Food Ordering");
            alert.setContentText("Food order placed successfully!");
            alert.show();
        }
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {

        orderIdTF.clear();
        guestIdTF.clear();
        foodItemCB.setValue(null);
        quantityTF.clear();
        totalPriceTF.clear();
        orderDateDP.setValue(null);
        orderStatusCB.setValue(null);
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

}

