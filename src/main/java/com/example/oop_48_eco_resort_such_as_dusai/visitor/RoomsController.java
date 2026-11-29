package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class RoomsController
{
    @javafx.fxml.FXML
    private TableView<Object> roomsTV;
    @javafx.fxml.FXML
    private TableColumn<Object, String> categoryCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> capacityCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> priceCOL;
    @javafx.fxml.FXML
    private TextArea detailsTA;
    @javafx.fxml.FXML
    private ComboBox<String> compareCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void amenitiesAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void photosAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void compareAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void policiesAB(ActionEvent actionEvent) {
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
}
