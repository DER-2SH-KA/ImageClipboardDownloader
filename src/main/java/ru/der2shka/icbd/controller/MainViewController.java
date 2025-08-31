package ru.der2shka.icbd.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import ru.der2shka.icbd.util.ClipboardHelper;

import java.awt.*;
import java.util.Objects;
import java.util.Optional;

import static ru.der2shka.icbd.util.ClipboardHelper.getTextFromClipboard;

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

        try {
            Optional<javafx.scene.image.Image> image = ClipboardHelper.getImageFromClipboard();

            if (image.isPresent()) {
                imgViewImageFromClipboard.setImage(image.get());
                lblWelcome.setText("Given!");
            }
            else lblWelcome.setText("Not found!");
        }
        catch (Exception ex) {
            ex.printStackTrace();
            lblWelcome.setText("Failed!");
        }
    }

    @FXML
    protected void onClick() {
        String text = ClipboardHelper.getTextFromClipboard();

        if (Objects.nonNull(text)) lblWelcome.setText(text);
    }
}
