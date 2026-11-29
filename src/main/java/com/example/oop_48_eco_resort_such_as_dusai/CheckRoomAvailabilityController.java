package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;

public class CheckRoomAvailabilityController {

    @javafx.fxml.FXML
    private TableColumn<Room, Double> priceTC;
    @javafx.fxml.FXML
    private TextField numberOfGuestsTF;
    @javafx.fxml.FXML
    private DatePicker checkInDP;
    @javafx.fxml.FXML
    private DatePicker checkOutDP;
    @javafx.fxml.FXML
    private TableColumn<Room, String> statusTC;
    @javafx.fxml.FXML
    private TableColumn<Room, String> roomNumberTC;
    @javafx.fxml.FXML
    private TableColumn<Room, String> roomTypeTC;
    @javafx.fxml.FXML
    private ComboBox<String> roomTypeCB;
    @javafx.fxml.FXML
    private TableColumn<Room, Integer> capacityTC;
    @javafx.fxml.FXML
    private TableView<Room> roomTable;

    private ArrayList<Room> roomList = RoomData.roomList;

    private Room selectedRoom;

    @javafx.fxml.FXML
    public void initialize() {

        roomTypeCB.getItems().addAll(
                "Any Room Type",
                "Standard",
                "Deluxe",
                "Suite"
        );

        roomTypeCB.setValue("Any Room Type");

        roomNumberTC.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        roomTypeTC.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        capacityTC.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("price"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("roomStatus"));
    }

    @javafx.fxml.FXML
    public void checkAvailabilityButtonOA(ActionEvent actionEvent) {

        if (checkInDP.getValue() == null || checkOutDP.getValue() == null ||
                numberOfGuestsTF.getText().isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill all fields.");
            alert.show();

        } else {

            int guests = Integer.parseInt(numberOfGuestsTF.getText());

            roomTable.getItems().clear();

            for (Room room : roomList) {

                if (room.getRoomStatus().equals("Available") &&
                        room.getCapacity() >= guests) {

                    if (roomTypeCB.getValue().equals("Any Room Type") ||
                            room.getRoomType().equals(roomTypeCB.getValue())) {

                        roomTable.getItems().add(room);
                    }
                }
            }

            if (roomTable.getItems().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("No available rooms found.");
                alert.show();
            }
        }
    }

    @javafx.fxml.FXML
    public void selectRoomButtonOA(ActionEvent actionEvent) {

        selectedRoom = roomTable.getSelectionModel().getSelectedItem();

        if (selectedRoom == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a room.");
            alert.show();

        } else {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Selected Room: " + selectedRoom.getRoomNumber());
            alert.show();
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOA(ActionEvent actionEvent) throws IOException {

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
}
