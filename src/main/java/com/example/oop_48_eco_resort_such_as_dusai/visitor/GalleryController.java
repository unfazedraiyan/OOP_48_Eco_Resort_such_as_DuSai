package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class GalleryController
{
    @javafx.fxml.FXML
    private ListView<String> photoLV;
    @javafx.fxml.FXML
    private TextArea captionTA;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void previousAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void nextAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void videoAB(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void detailsAB(ActionEvent actionEvent) {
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
