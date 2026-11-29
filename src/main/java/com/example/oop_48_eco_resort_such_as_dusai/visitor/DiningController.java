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

public class DiningController
{
    @javafx.fxml.FXML
    private TableView<Object> menuTV;
    @javafx.fxml.FXML
    private TableColumn<Object, String> itemCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> categoryCOL;
    @javafx.fxml.FXML
    private TableColumn<Object, String> priceCOL;
    @javafx.fxml.FXML
    private TextArea detailsTA;
    @javafx.fxml.FXML
    private ComboBox<String> menucategoryCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void viewmenuAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void facilitiesAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void hoursAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void contactAB(ActionEvent actionEvent) {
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
