package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import com.example.oop_48_eco_resort_such_as_dusai.DataManager;
import java.util.List;
import javafx.stage.Stage;

import java.io.IOException;

public class OffersController
{
    @javafx.fxml.FXML
    private TableView<Offer> offersTV;
    @javafx.fxml.FXML
    private TableColumn<Offer, String> offerCOL;
    @javafx.fxml.FXML
    private TableColumn<Offer, String> validityCOL;
    @javafx.fxml.FXML
    private TableColumn<Offer, String> statusCOL;
    @javafx.fxml.FXML
    private TextArea detailsTA;

    @javafx.fxml.FXML
    public void initialize() {
        offerCOL.setCellValueFactory(new PropertyValueFactory<>("name"));
        validityCOL.setCellValueFactory(new PropertyValueFactory<>("validity"));
        statusCOL.setCellValueFactory(new PropertyValueFactory<>("status"));
        List<Offer> offers = DataManager.getList("data/offers.bin");
        if (offers.isEmpty()) {
            offers.add(new Offer("Winter Eco Package", "1 Nov 2026 - 28 Feb 2027", "Active", "Booking must be made 7 days before arrival. Not valid with other offers.", "2 nights in an Eco Cottage, all breakfasts, one guided trek, one boat ride."));
            offers.add(new Offer("Weekend Getaway", "Every Friday - Saturday", "Active", "Subject to room availability. Advance payment of 30 percent is required.", "1 night stay, breakfast and dinner, campfire night."));
            offers.add(new Offer("Family Holiday Package", "20 Dec 2026 - 5 Jan 2027", "Upcoming", "Minimum 3 nights stay. Children under 5 stay free.", "3 nights in a Family Suite, all meals, cycling and boat ride for the family."));
            offers.add(new Offer("Monsoon Special", "1 Jun 2026 - 30 Sep 2026", "Expired", "This offer has ended.", "2 nights stay with breakfast and a rainy day nature walk."));
            DataManager.saveList("data/offers.bin", offers);
        }
        offersTV.setItems(FXCollections.observableArrayList(offers));
        detailsTA.setWrapText(true);
        detailsTA.setEditable(false);
        offersTV.getSelectionModel().selectedItemProperty().addListener((obs, oldRow, newRow) -> {
            if (newRow != null) {
                detailsTA.setText(newRow.getName() + "\nValid: " + newRow.getValidity() + "\nStatus: " + newRow.getStatus());
            }
        });
        offersTV.getSelectionModel().selectFirst();
    }

    @javafx.fxml.FXML
    public void termsAB(ActionEvent actionEvent) {
        Offer selected = offersTV.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Select an offer first!");
            return;
        }
        detailsTA.setText("Terms and conditions of " + selected.getName() + ":\n\n" + selected.getTerms());
    }

    @javafx.fxml.FXML
    public void packageAB(ActionEvent actionEvent) {
        Offer selected = offersTV.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Select an offer first!");
            return;
        }
        detailsTA.setText("Package details of " + selected.getName() + ":\n\n" + selected.getPackageDetails());
    }

    @javafx.fxml.FXML
    public void inquiryAB(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("visitor/Inquiry.fxml"));
        root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Make an Inquiry");
        stage.show();
    }

    @javafx.fxml.FXML
    public void backAB(ActionEvent actionEvent) throws IOException {
        Parent root = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("visitor/VisitorDashboard.fxml"));
        root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Visitor Dashboard");
        stage.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
