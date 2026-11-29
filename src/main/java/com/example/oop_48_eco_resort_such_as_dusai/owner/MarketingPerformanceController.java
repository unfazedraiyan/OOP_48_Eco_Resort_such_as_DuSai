package com.example.oop_48_eco_resort_such_as_dusai.owner;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class MarketingPerformanceController
{
    @javafx.fxml.FXML
    private TableView<Object> campaignTV;
    @javafx.fxml.FXML
    private TableColumn<Object, String> campaignCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> reachCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> inquiriesCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> bookingsCOL;
    @javafx.fxml.FXML
    private TextArea resultTA;
    @javafx.fxml.FXML
    private ComboBox<String> campaignCB;
    @javafx.fxml.FXML
    private ComboBox<String> comparewithCB;
    @javafx.fxml.FXML
    private DatePicker startDP;
    @javafx.fxml.FXML
    private DatePicker endDP;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loadAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void compareAB(ActionEvent actionEvent) {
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
