package com.sqcapp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {

    @FXML private Button loadButton;
    @FXML private Label statusLabel;

    @FXML
    private void initialize() {
        loadButton.setOnAction(e -> statusLabel.setText("CSV loaded successfully!"));
    }
}
