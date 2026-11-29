package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import com.example.oop_48_eco_resort_such_as_dusai.DataManager;
import java.util.List;
import javafx.stage.Stage;

import java.io.IOException;

public class InquiryController
{
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TextField phoneTF;
    @javafx.fxml.FXML
    private TextField emailTF;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TextField subjectTF;
    @javafx.fxml.FXML
    private TextArea messageTA;
    @javafx.fxml.FXML
    private Label referenceLB;

    @javafx.fxml.FXML
    public void initialize() {
        categoryCB.getItems().addAll("Room Inquiry", "Activity Inquiry", "Dining Inquiry", "Offer Inquiry", "General Inquiry");
    }

    @javafx.fxml.FXML
    public void submitAB(ActionEvent actionEvent) {
        String name = nameTF.getText();
        String phone = phoneTF.getText();
        String email = emailTF.getText();
        String subject = subjectTF.getText();
        String message = messageTA.getText();

        if (categoryCB.getValue() == null) {
            showAlert("Error", "Please select an inquiry category!");
        } else if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || subject.isEmpty() || message.isEmpty()) {
            showAlert("Error", "All fields must be filled!");
        } else if (!email.contains("@")) {
            showAlert("Error", "Enter a valid email address!");
        } else {
            referenceno = "INQ-" + (1000 + (int) (Math.random() * 9000));
            Inquiry inquiry = new Inquiry(name, phone, email, categoryCB.getValue(), subject, message, referenceno);
            List<Inquiry> inquiryList = DataManager.getList("data/inquiries.bin");
            inquiryList.add(inquiry);
            DataManager.saveList("data/inquiries.bin", inquiryList);
            referenceLB.setText(referenceno);
            showAlert("Success", "Inquiry submitted. Reference: " + referenceno);
            nameTF.clear();
            phoneTF.clear();
            emailTF.clear();
            subjectTF.clear();
            messageTA.clear();
        }
    }

    @javafx.fxml.FXML
    public void confirmAB(ActionEvent actionEvent) {
        if (referenceno.isEmpty()) {
            showAlert("Error", "No inquiry submitted yet!");
        } else {
            showAlert("Inquiry Confirmation", "Your inquiry reference number is " + referenceno);
        }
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

    private String referenceno = "";

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
