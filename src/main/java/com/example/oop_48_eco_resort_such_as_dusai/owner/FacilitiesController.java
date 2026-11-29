package com.example.oop_48_eco_resort_such_as_dusai.owner;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class FacilitiesController
{
    @javafx.fxml.FXML
    private TableView<Object> facilityTV;
    @javafx.fxml.FXML
    private TableColumn<Object, String> facilityCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> facilitystatusCOL;
    @javafx.fxml.FXML
    private TableView<Object> maintenanceTV;
    @javafx.fxml.FXML
    private TableColumn<Object, String> requestCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> priorityCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> requeststatusCOL;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private ComboBox<String> statusCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void maintenanceAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void filterAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void exportAB(ActionEvent actionEvent) {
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
}
