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

public class StaffOverviewController
{
    @javafx.fxml.FXML
    private TableView<Object> staffTV;
    @javafx.fxml.FXML
    private TableColumn<Object, String> nameCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> departmentCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> presentCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> absentCOL;
    @javafx.fxml.FXML
    private TextArea performanceTA;
    @javafx.fxml.FXML
    private ComboBox<String> departmentCB;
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
    public void performanceAB(ActionEvent actionEvent) {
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
