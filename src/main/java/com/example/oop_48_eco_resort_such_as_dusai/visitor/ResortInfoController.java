package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import com.example.oop_48_eco_resort_such_as_dusai.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class ResortInfoController
{
    @javafx.fxml.FXML
    private TextArea infoTA;
    @javafx.fxml.FXML
    private ComboBox<String> facilityCB;

    @javafx.fxml.FXML
    public void initialize() {
        facilityCB.getItems().addAll("All", "Accommodation", "Dining", "Recreation", "Wellness");
        facilityCB.setValue("All");
        infoTA.setWrapText(true);
        infoTA.setEditable(false);
        infoTA.setText(ABOUT);
    }

    @javafx.fxml.FXML
    public void aboutAB(ActionEvent actionEvent) {
        infoTA.setText(ABOUT);
    }

    @javafx.fxml.FXML
    public void facilitiesAB(ActionEvent actionEvent) {
        String category = facilityCB.getValue();
        String text = "";
        if (category.equals("All") || category.equals("Accommodation")) {
            text += "ACCOMMODATION\n- Standard Rooms\n- Deluxe Rooms\n- Eco Cottages\n- Family Suites\n\n";
        }
        if (category.equals("All") || category.equals("Dining")) {
            text += "DINING\n- Main Restaurant\n- Outdoor Dining Area\n- Tea and Snacks Corner\n\n";
        }
        if (category.equals("All") || category.equals("Recreation")) {
            text += "RECREATION\n- Swimming Pool\n- Boat Dock\n- Campfire Area\n- Walking Trails\n\n";
        }
        if (category.equals("All") || category.equals("Wellness")) {
            text += "WELLNESS\n- Yoga Garden\n- Massage Room\n- Quiet Reading Corner\n";
        }
        infoTA.setText(text);
    }

    @javafx.fxml.FXML
    public void ecoAB(ActionEvent actionEvent) {
        infoTA.setText("ECO AND SUSTAINABILITY\n\n" +
                "- Solar power for common areas\n" +
                "- Rainwater harvesting\n" +
                "- Plastic-free rooms and restaurant\n" +
                "- Local materials used in cottages\n" +
                "- Tree planting program with guests\n\n" +
                "Sample text. Replace it with the real sustainability information.");
    }

    @javafx.fxml.FXML
    public void contactAB(ActionEvent actionEvent) {
        infoTA.setText("CONTACT INFORMATION\n\n" +
                "Phone: +880 1XXX-XXXXXX\n" +
                "Email: info@dusairesort.com\n" +
                "Reception: open every day, 8:00 AM - 10:00 PM\n\n" +
                "Sample details. Replace them with the real contact information.");
    }

    @javafx.fxml.FXML
    public void highlightsAB(ActionEvent actionEvent) {
        infoTA.setText("RESORT HIGHLIGHTS\n\n" +
                "* Eco cottages surrounded by nature\n" +
                "* Guided jungle trekking and bird watching\n" +
                "* Boat rides and campfire nights\n" +
                "* Fresh local food at the main restaurant\n" +
                "* Seasonal holiday packages");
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

    private static final String ABOUT = "DUSAI ECO RESORT\n\n" +
            "An eco-friendly resort surrounded by nature, made for guests who want a peaceful stay " +
            "close to the environment.\n\n" +
            "Sample text. Replace it with the real resort overview.";
}
