package com.sqcapp.controller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

public class SetupController {

    @FXML
    private TextField productNameField;

    @FXML
    private TextField targetValueField;

    @FXML
    private ComboBox<String> confidenceLevelBox;

    @FXML
    private Label statusLabel;

    @FXML
    private Button generateButton;

    @FXML
    public void initialize() {
        confidenceLevelBox.getItems().addAll("90%", "95%", "99%");
    }

    @FXML
    private void onGenerateCSV() {
        String productName = productNameField.getText();
        String targetValue = targetValueField.getText();
        String confidence = confidenceLevelBox.getValue();

        if (productName.isEmpty() || targetValue.isEmpty() || confidence == null) {
            statusLabel.setText("⚠️ Please fill all fields correctly.");
            return;
        }

        try {
            double target = Double.parseDouble(targetValue);
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Sample CSV File");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
            File file = fileChooser.showSaveDialog(generateButton.getScene().getWindow());

            if (file != null) {
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("Product Name,Target Value,Confidence Level,Sample Value\n");
                    writer.write(String.format("%s,%.2f,%s,\n", productName, target, confidence));
                    statusLabel.setText("✅ CSV file created successfully!");
                }
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("❌ Target value must be a number.");
        } catch (IOException e) {
            statusLabel.setText("❌ Error writing file.");
        }
    }
    @FXML
    private void onOpenAnalysis() throws IOException {
      javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/sqcapp/view/analysis_view.fxml"));
      javafx.scene.Scene scene = new javafx.scene.Scene(loader.load(), 400, 350);
      javafx.stage.Stage stage = new javafx.stage.Stage();
      stage.setTitle("SQC Analysis");
      stage.setScene(scene);
      stage.show();
}

}
