package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class GuestManagementController
{
    @javafx.fxml.FXML
    private TableView<Guest> guestTable;
    @javafx.fxml.FXML
    private TableColumn<Guest, String> guestNameTC;
    @javafx.fxml.FXML
    private TextField searchGuestTF;
    @javafx.fxml.FXML
    private TextField identificationNumberTF;
    @javafx.fxml.FXML
    private TextField phoneNumberTF;
    @javafx.fxml.FXML
    private TextField guestNameTF;
    @javafx.fxml.FXML
    private TableColumn<Guest, String> guestIdTC;
    @javafx.fxml.FXML
    private TableColumn<Guest, String> phoneNumberTC;
    @javafx.fxml.FXML
    private TableColumn<Guest, String> identificationNumberTC;
    @javafx.fxml.FXML
    private TextField guestIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        guestIdTC.setCellValueFactory(new PropertyValueFactory<>("guestId"));
        guestNameTC.setCellValueFactory(new PropertyValueFactory<>("guestName"));
        phoneNumberTC.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        identificationNumberTC.setCellValueFactory(new PropertyValueFactory<>("identificationNumber"));
    }

    @javafx.fxml.FXML
    public void deleteGuestButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void addGuestButtonOA(ActionEvent actionEvent) {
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
    public void updateGuestButtonOA(ActionEvent actionEvent) {
    }
}