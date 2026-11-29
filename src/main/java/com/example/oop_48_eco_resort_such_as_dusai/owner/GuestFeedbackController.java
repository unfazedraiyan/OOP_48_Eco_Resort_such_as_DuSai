package com.example.oop_48_eco_resort_such_as_dusai.owner;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;
import com.example.oop_48_eco_resort_such_as_dusai.DataManager;
import java.util.List;
import javafx.stage.Stage;

import java.io.IOException;

public class GuestFeedbackController
{
    @javafx.fxml.FXML
    private TableView<Feedback> feedbackTV;
    @javafx.fxml.FXML
    private TableColumn<Feedback, String> guestCOL;
    @javafx.fxml.FXML
    private TableColumn<Feedback, String> ratingCOL;
    @javafx.fxml.FXML
    private TableColumn<Feedback, String> categoryCOL;
    @javafx.fxml.FXML
    private TableColumn<Feedback, String> statusCOL;
    @javafx.fxml.FXML
    private TextArea detailsTA;
    @javafx.fxml.FXML
    private DatePicker startDP;
    @javafx.fxml.FXML
    private DatePicker endDP;
    @javafx.fxml.FXML
    private ComboBox<String> filterCB;
    @javafx.fxml.FXML
    private Label averageLB;

    @javafx.fxml.FXML
    public void initialize() {
        guestCOL.setCellValueFactory(new PropertyValueFactory<>("guest"));
        ratingCOL.setCellValueFactory(new PropertyValueFactory<>("rating"));
        categoryCOL.setCellValueFactory(new PropertyValueFactory<>("category"));
        statusCOL.setCellValueFactory(new PropertyValueFactory<>("status"));
        startDP.setValue(LocalDate.now().minusDays(30));
        endDP.setValue(LocalDate.now());
        filterCB.getItems().addAll("All", "Room", "Dining", "Activities", "Resolved", "Pending");
        filterCB.setValue("All");
        detailsTA.setWrapText(true);
        detailsTA.setEditable(false);
        allFeedback = OwnerData.getFeedback();
        feedbackTV.getSelectionModel().selectedItemProperty().addListener((obs, oldRow, newRow) -> {
            if (newRow != null) {
                detailsTA.setText(newRow.getGuest() + " - Rating " + newRow.getRating() + "/5\nDate: " + newRow.getDate() + "\nCategory: " + newRow.getCategory() + "\nStatus: " + newRow.getStatus() + "\n\n" + newRow.getComment());
            }
        });
        applyFilter();
    }

    @javafx.fxml.FXML
    public void loadAB(ActionEvent actionEvent) {
        filterCB.setValue("All");
        applyFilter();
    }

    @javafx.fxml.FXML
    public void filterAB(ActionEvent actionEvent) {
        applyFilter();
    }

    @javafx.fxml.FXML
    public void exportAB(ActionEvent actionEvent) {
        String text = "GUEST FEEDBACK SUMMARY\n" + startDP.getValue() + " to " + endDP.getValue() + "\n\n";
        for (Feedback f : feedbackTV.getItems()) {
            text += f.getDate() + " | " + f.getGuest() + " | " + f.getRating() + " | " + f.getCategory() + " | " + f.getStatus() + "\n";
        }
        text += "\nAverage rating: " + averageLB.getText();
        DataManager.saveText("guest_feedback.txt", text);
        showAlert("Export", "Feedback summary saved to guest_feedback.txt");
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

    private List<Feedback> allFeedback;

    private void applyFilter() {
        if (!datesOk()) {
            return;
        }
        LocalDate start = startDP.getValue();
        LocalDate end = endDP.getValue();
        ObservableList<Feedback> shown = FXCollections.observableArrayList();
        double total = 0;
        for (Feedback f : allFeedback) {
            LocalDate date = LocalDate.parse(f.getDate());
            boolean inRange = !date.isBefore(start) && !date.isAfter(end);
            String filter = filterCB.getValue();
            boolean filterOk = filter.equals("All") || filter.equals(f.getCategory()) || filter.equals(f.getStatus());
            if (inRange && filterOk) {
                shown.add(f);
                total += Integer.parseInt(f.getRating());
            }
        }
        feedbackTV.setItems(shown);
        if (shown.size() > 0) {
            averageLB.setText(String.format("%.1f / 5", total / shown.size()));
        } else {
            averageLB.setText("-");
        }
    }
}
