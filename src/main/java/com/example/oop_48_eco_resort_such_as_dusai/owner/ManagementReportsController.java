package com.example.oop_48_eco_resort_such_as_dusai.owner;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import java.time.LocalDate;
import com.example.oop_48_eco_resort_such_as_dusai.DataManager;
import java.util.List;
import javafx.stage.Stage;

import java.io.IOException;

public class ManagementReportsController
{
    @javafx.fxml.FXML
    private TextArea previewTA;
    @javafx.fxml.FXML
    private DatePicker startDP;
    @javafx.fxml.FXML
    private DatePicker endDP;
    @javafx.fxml.FXML
    private CheckBox operationalCHK;
    @javafx.fxml.FXML
    private CheckBox reservationCHK;
    @javafx.fxml.FXML
    private CheckBox financialCHK;
    @javafx.fxml.FXML
    private CheckBox feedbackCHK;

    @javafx.fxml.FXML
    public void initialize() {
        startDP.setValue(LocalDate.now().minusDays(30));
        endDP.setValue(LocalDate.now());
        operationalCHK.setSelected(true);
        reservationCHK.setSelected(true);
        financialCHK.setSelected(true);
        feedbackCHK.setSelected(true);
        previewTA.setWrapText(true);
        previewTA.setEditable(false);
        previewTA.setText("Select the period and sections, then click Load Data and Generate Report.");
    }

    @javafx.fxml.FXML
    public void loadAB(ActionEvent actionEvent) {
        if (!datesOk()) {
            return;
        }
        if (!operationalCHK.isSelected() && !reservationCHK.isSelected() && !financialCHK.isSelected() && !feedbackCHK.isSelected()) {
            showAlert("Error", "Select at least one report section!");
            return;
        }
        loaded = true;
        previewTA.setText("Data loaded for " + startDP.getValue() + " to " + endDP.getValue() + ".\nNow click Generate Report.");
    }

    @javafx.fxml.FXML
    public void generateAB(ActionEvent actionEvent) {
        if (!loaded) {
            showAlert("Error", "Load the data first!");
            return;
        }
        LocalDate start = startDP.getValue();
        LocalDate end = endDP.getValue();
        String report = "DUSAI ECO RESORT - MANAGEMENT REPORT\n";
        report += "Period: " + start + " to " + end + "\n\n";

        if (operationalCHK.isSelected()) {
            int occupied = 0;
            for (Reservation r : OwnerData.getReservations()) {
                LocalDate checkIn = LocalDate.parse(r.getCheckIn());
                LocalDate checkOut = LocalDate.parse(r.getCheckOut());
                LocalDate today = LocalDate.now();
                if (r.getStatus().equals("Confirmed") && !today.isBefore(checkIn) && today.isBefore(checkOut)) {
                    occupied++;
                }
            }
            report += "OPERATIONAL\nRooms occupied today: " + occupied + " of 10 (" + (occupied * 100 / 10) + "%)\n\n";
        }

        if (reservationCHK.isSelected()) {
            int confirmed = 0;
            int pending = 0;
            int cancelled = 0;
            for (Reservation r : OwnerData.getReservations()) {
                LocalDate checkIn = LocalDate.parse(r.getCheckIn());
                if (!checkIn.isBefore(start) && !checkIn.isAfter(end)) {
                    if (r.getStatus().equals("Confirmed")) {
                        confirmed++;
                    } else if (r.getStatus().equals("Pending")) {
                        pending++;
                    } else {
                        cancelled++;
                    }
                }
            }
            report += "RESERVATIONS (check-in inside the period)\nConfirmed: " + confirmed + "\nPending: " + pending + "\nCancelled: " + cancelled + "\nTotal: " + (confirmed + pending + cancelled) + "\n\n";
        }

        if (financialCHK.isSelected()) {
            int income = 0;
            int expenses = 0;
            for (FinanceItem f : OwnerData.getIncome()) {
                income += Integer.parseInt(f.getAmount());
            }
            for (FinanceItem f : OwnerData.getExpenses()) {
                expenses += Integer.parseInt(f.getAmount());
            }
            report += "FINANCIAL SUMMARY\nTotal income: BDT " + income + "\nTotal expenses: BDT " + expenses + "\nNet result: BDT " + (income - expenses) + "\n\n";
        }

        if (feedbackCHK.isSelected()) {
            int count = 0;
            int resolved = 0;
            int pending = 0;
            double total = 0;
            for (Feedback f : OwnerData.getFeedback()) {
                LocalDate date = LocalDate.parse(f.getDate());
                if (!date.isBefore(start) && !date.isAfter(end)) {
                    count++;
                    total += Integer.parseInt(f.getRating());
                    if (f.getStatus().equals("Resolved")) {
                        resolved++;
                    } else {
                        pending++;
                    }
                }
            }
            report += "GUEST FEEDBACK\nFeedback received: " + count + "\n";
            if (count > 0) {
                report += "Average rating: " + String.format("%.1f", total / count) + " / 5\n";
            }
            report += "Resolved: " + resolved + "\nPending: " + pending + "\n\n";
        }

        report += "Sample data. Replace it with your real data later.";
        previewTA.setText(report);
    }

    @javafx.fxml.FXML
    public void saveAB(ActionEvent actionEvent) {
        if (!previewTA.getText().startsWith("DUSAI")) {
            showAlert("Error", "Generate the report first!");
            return;
        }
        DataManager.saveText("management_report.txt", previewTA.getText());
        showAlert("Export", "Management report saved to management_report.txt");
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

    private boolean datesOk() {
        LocalDate start = startDP.getValue();
        LocalDate end = endDP.getValue();
        if (start == null || end == null) {
            showAlert("Error", "Select start and end dates!");
            return false;
        }
        if (end.isBefore(start)) {
            showAlert("Error", "End date cannot be before start date!");
            return false;
        }
        return true;
    }

    private boolean loaded = false;
}
