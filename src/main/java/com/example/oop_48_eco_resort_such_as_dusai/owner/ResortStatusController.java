package com.example.oop_48_eco_resort_such_as_dusai.owner;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.stage.Stage;

import java.io.IOException;

public class ResortStatusController
{
    @javafx.fxml.FXML
    private TextArea statusTA;
    @javafx.fxml.FXML
    private DatePicker periodDP;
    @javafx.fxml.FXML
    private Label occupancyLB;
    @javafx.fxml.FXML
    private Label bookingsLB;

    @javafx.fxml.FXML
    public void initialize() {
        periodDP.setValue(LocalDate.now());
        statusTA.setWrapText(true);
        statusTA.setEditable(false);
        allReservations = OwnerData.getReservations();
        statusTA.setText(occupancyText(periodDP.getValue()) + "\n\n" + bookingText(periodDP.getValue()));
    }

    @javafx.fxml.FXML
    public void occupancyAB(ActionEvent actionEvent) {
        if (periodDP.getValue() == null) {
            showAlert("Error", "Select a date!");
            return;
        }
        statusTA.setText(occupancyText(periodDP.getValue()));
    }

    @javafx.fxml.FXML
    public void bookingstatusAB(ActionEvent actionEvent) {
        if (periodDP.getValue() == null) {
            showAlert("Error", "Select a date!");
            return;
        }
        statusTA.setText(bookingText(periodDP.getValue()));
    }

    @javafx.fxml.FXML
    public void refreshAB(ActionEvent actionEvent) {
        if (periodDP.getValue() == null) {
            showAlert("Error", "Select a date!");
            return;
        }
        allReservations = OwnerData.getReservations();
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm"));
        statusTA.setText("Last refreshed: " + time + "\n\n" + occupancyText(periodDP.getValue()) + "\n\n" + bookingText(periodDP.getValue()));
    }

    @javafx.fxml.FXML
    public void backAB(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("owner/OwnerDashboard.fxml"));
        root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Owner Dashboard");
        stage.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static final int TOTAL_ROOMS = 10;
    private List<Reservation> allReservations;

    private boolean isStaying(Reservation r, LocalDate date) {
        LocalDate checkIn = LocalDate.parse(r.getCheckIn());
        LocalDate checkOut = LocalDate.parse(r.getCheckOut());
        return !date.isBefore(checkIn) && date.isBefore(checkOut);
    }

    private String occupancyText(LocalDate date) {
        int standard = 0;
        int deluxe = 0;
        int cottage = 0;
        int suite = 0;
        for (Reservation r : allReservations) {
            if (r.getStatus().equals("Confirmed") && isStaying(r, date)) {
                if (r.getRoomCategory().equals("Standard Room")) {
                    standard++;
                } else if (r.getRoomCategory().equals("Deluxe Room")) {
                    deluxe++;
                } else if (r.getRoomCategory().equals("Eco Cottage")) {
                    cottage++;
                } else {
                    suite++;
                }
            }
        }
        int occupied = standard + deluxe + cottage + suite;
        int percent = occupied * 100 / TOTAL_ROOMS;
        occupancyLB.setText(occupied + " of " + TOTAL_ROOMS + " rooms (" + percent + "%)");
        return "OCCUPANCY ON " + date + "\n\n" +
                "Standard Rooms: " + standard + " of 4\n" +
                "Deluxe Rooms: " + deluxe + " of 3\n" +
                "Eco Cottages: " + cottage + " of 2\n" +
                "Family Suites: " + suite + " of 1\n\n" +
                "Total: " + occupied + " of " + TOTAL_ROOMS + " rooms occupied";
    }

    private String bookingText(LocalDate date) {
        int confirmed = 0;
        int pending = 0;
        int cancelled = 0;
        for (Reservation r : allReservations) {
            if (isStaying(r, date)) {
                if (r.getStatus().equals("Confirmed")) {
                    confirmed++;
                } else if (r.getStatus().equals("Pending")) {
                    pending++;
                } else {
                    cancelled++;
                }
            }
        }
        bookingsLB.setText("Confirmed " + confirmed + " | Pending " + pending + " | Cancelled " + cancelled);
        return "BOOKING STATUS ON " + date + "\n\n" +
                "Confirmed bookings: " + confirmed + "\n" +
                "Pending bookings: " + pending + "\n" +
                "Cancelled bookings: " + cancelled;
    }
}
