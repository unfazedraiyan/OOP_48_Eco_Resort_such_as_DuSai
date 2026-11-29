
package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class RoomManagementController {

    @javafx.fxml.FXML
    private TableColumn<Room, Double> priceTC;

    @javafx.fxml.FXML
    private TextField priceTF;

    @javafx.fxml.FXML
    private TableColumn<Room, String> roomStatusTC;

    @javafx.fxml.FXML
    private ComboBox<String> roomTypeCB;

    @javafx.fxml.FXML
    private TableColumn<Room, Integer> capacityTC;

    @javafx.fxml.FXML
    private TextField facilitiesTF;

    @javafx.fxml.FXML
    private TextField capacityTF;

    @javafx.fxml.FXML
    private TableView<Room> roomTable;

    @javafx.fxml.FXML
    private TableColumn<Room, String> facilitiesTC;

    @javafx.fxml.FXML
    private ComboBox<String> roomStatusCB;

    @javafx.fxml.FXML
    private TableColumn<Room, String> roomNumberTC;

    @javafx.fxml.FXML
    private TableColumn<Room, String> roomTypeTC;

    @javafx.fxml.FXML
    private TextField roomNumberTF;


    private ArrayList<Room> roomList = RoomData.roomList;

    private Room selectedRoom;


    @javafx.fxml.FXML
    public void initialize() {

        roomTypeCB.getItems().addAll(
                "Standard",
                "Deluxe",
                "Suite"
        );

        roomStatusCB.getItems().addAll(
                "Available",
                "Reserved",
                "Occupied",
                "Cleaning",
                "Maintenance"
        );

        roomNumberTC.setCellValueFactory(
                new PropertyValueFactory<>("roomNumber"));

        roomTypeTC.setCellValueFactory(
                new PropertyValueFactory<>("roomType"));

        capacityTC.setCellValueFactory(
                new PropertyValueFactory<>("capacity"));

        priceTC.setCellValueFactory(
                new PropertyValueFactory<>("price"));

        facilitiesTC.setCellValueFactory(
                new PropertyValueFactory<>("facilities"));

        roomStatusTC.setCellValueFactory(
                new PropertyValueFactory<>("roomStatus"));

        roomTable.getItems().addAll(roomList);


        roomTable.setOnMouseClicked(event -> {

            selectedRoom = roomTable.getSelectionModel().getSelectedItem();

            if (selectedRoom != null) {

                roomNumberTF.setText(selectedRoom.getRoomNumber());
                roomTypeCB.setValue(selectedRoom.getRoomType());
                capacityTF.setText(String.valueOf(selectedRoom.getCapacity()));
                priceTF.setText(String.valueOf(selectedRoom.getPrice()));
                facilitiesTF.setText(selectedRoom.getFacilities());
                roomStatusCB.setValue(selectedRoom.getRoomStatus());

            }
        });
    }


    @javafx.fxml.FXML
    public void addRoomButtonOA(ActionEvent actionEvent) {

        String roomNumber = roomNumberTF.getText();
        String roomType = roomTypeCB.getValue();
        String capacityText = capacityTF.getText();
        String priceText = priceTF.getText();
        String facilities = facilitiesTF.getText();
        String roomStatus = roomStatusCB.getValue();

        if (roomNumber.isEmpty() ||
                roomType == null ||
                capacityText.isEmpty() ||
                priceText.isEmpty() ||
                facilities.isEmpty() ||
                roomStatus == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill all the fields.");
            alert.show();
            return;
        }

        try {

            int capacity = Integer.parseInt(capacityText);
            double price = Double.parseDouble(priceText);

            if (capacity <= 0 || price < 0) {

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Please enter valid capacity and price.");
                alert.show();
                return;
            }

            Room room = new Room(
                    roomNumber,
                    roomType,
                    capacity,
                    price,
                    facilities,
                    roomStatus
            );

            roomList.add(room);

            roomTable.getItems().clear();
            roomTable.getItems().addAll(roomList);

            roomNumberTF.clear();
            capacityTF.clear();
            priceTF.clear();
            facilitiesTF.clear();

            roomTypeCB.setValue(null);
            roomStatusCB.setValue(null);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Room added successfully!");
            alert.show();

        } catch (NumberFormatException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Capacity and Price must be numbers.");
            alert.show();
        }
    }


    @javafx.fxml.FXML
    public void updateRoomButtonOA(ActionEvent actionEvent) {

        if (selectedRoom == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a room first.");
            alert.show();
            return;
        }

        try {

            String roomNumber = roomNumberTF.getText();
            String roomType = roomTypeCB.getValue();
            String capacityText = capacityTF.getText();
            String priceText = priceTF.getText();
            String facilities = facilitiesTF.getText();
            String roomStatus = roomStatusCB.getValue();

            if (roomNumber.isEmpty() ||
                    roomType == null ||
                    capacityText.isEmpty() ||
                    priceText.isEmpty() ||
                    facilities.isEmpty() ||
                    roomStatus == null) {

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Please fill all the fields.");
                alert.show();
                return;
            }

            int capacity = Integer.parseInt(capacityText);
            double price = Double.parseDouble(priceText);

            if (capacity <= 0 || price < 0) {

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Please enter valid capacity and price.");
                alert.show();
                return;
            }

            selectedRoom.setRoomNumber(roomNumber);
            selectedRoom.setRoomType(roomType);
            selectedRoom.setCapacity(capacity);
            selectedRoom.setPrice(price);
            selectedRoom.setFacilities(facilities);
            selectedRoom.setRoomStatus(roomStatus);

            roomTable.refresh();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Room updated successfully!");
            alert.show();

        } catch (NumberFormatException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter valid numbers.");
            alert.show();
        }
    }


    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent)throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ReservationOfficerDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Eco Resort Dusai");
        stage.setScene(scene);
        stage.show();
    }

}
