package com.example.oop_48_eco_resort_such_as_dusai;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class UserLogInDashboardController {

    @FXML
    private PasswordField passLogInTF;

    @FXML
    private PasswordField password;

    @FXML
    private ComboBox<String> userComboBox;

    @FXML
    private TextField showPasswordField;

    @FXML
    private CheckBox showPass;

    @FXML
    private Label loginInfo;

    @FXML
    private TextField userField;

    @FXML
    private PasswordField confirmPassword;

    @FXML
    private Label createInfo;


    @FXML
    public void initialize() {

        userComboBox.getItems().addAll(
                "Guest",
                "Reservation Officer"
        );

        showPasswordField.setVisible(false);
        showPasswordField.setManaged(false);
    }


    @FXML
    public void forgetPassword(ActionEvent actionEvent) {

        loginInfo.setText(
                "Please contact admin to reset password."
        );
    }


    @FXML
    public void showPassword(ActionEvent actionEvent) {

        if (showPass.isSelected()) {

            showPasswordField.setText(passLogInTF.getText());

            showPasswordField.setVisible(true);
            showPasswordField.setManaged(true);

            passLogInTF.setVisible(false);
            passLogInTF.setManaged(false);

        } else {

            passLogInTF.setText(showPasswordField.getText());

            passLogInTF.setVisible(true);
            passLogInTF.setManaged(true);

            showPasswordField.setVisible(false);
            showPasswordField.setManaged(false);
        }
    }


    @FXML
    public void createAccount(ActionEvent actionEvent) {

        String username = userField.getText();
        String pass = password.getText();
        String confirmPass = confirmPassword.getText();

        if (username.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {

            createInfo.setText("Please fill all fields!");
            return;
        }

        if (!pass.equals(confirmPass)) {

            createInfo.setText("Passwords do not match!");
            return;
        }

        createInfo.setText("Account created successfully!");
    }


    @FXML
    public void Login(ActionEvent actionEvent) {

        String role = userComboBox.getValue();
        String pass = passLogInTF.getText();

        if (role == null || pass.isEmpty()) {

            loginInfo.setText("Please select role and enter password!");
            return;
        }

        try {

            Stage stage = (Stage) loginInfo.getScene().getWindow();

            if (role.equals("Guest") && pass.equals("12345")) {

                FXMLLoader loader = new FXMLLoader(
                        HelloApplication.class.getResource("GuestDashboard.fxml"));

                Scene scene = new Scene(loader.load());

                stage.setTitle("Guest Dashboard");
                stage.setScene(scene);
            }

            else if (role.equals("Reservation Officer") && pass.equals("12345")) {

                FXMLLoader loader = new FXMLLoader(
                        HelloApplication.class.getResource("ReservationOfficerDashboard.fxml"));

                Scene scene = new Scene(loader.load());

                stage.setTitle("Reservation Officer Dashboard");
                stage.setScene(scene);
            }

            else {

                loginInfo.setText("Invalid role or password!");
            }

        } catch (Exception e) {

            e.printStackTrace();
            loginInfo.setText("Error loading dashboard!");
        }
    }
}
