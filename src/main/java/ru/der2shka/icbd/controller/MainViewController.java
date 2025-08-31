package ru.der2shka.icbd.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class MainViewController {
    @FXML
    private Label lblWelcome;

    @FXML
    private Button btnGiveImageFromClipboard;

    @FXML
    private ImageView imgViewImageFromClipboard;

    @FXML
    protected void onGiveImageFromClipboard_clicked() {
        lblWelcome.setText("Pressed!");
    }
}
