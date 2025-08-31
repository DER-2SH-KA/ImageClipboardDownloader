package ru.der2shka.icbd.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ru.der2shka.icbd.util.ClipboardHelper;
import ru.der2shka.icbd.util.ImageHelper;

import java.awt.image.BufferedImage;
import java.util.Objects;
import java.util.Optional;

public class MainViewController {
    @FXML
    private Label lblWelcome;

    @FXML
    private Button btnGiveImageFromClipboard;

    @FXML
    private ImageView imgViewImageFromClipboard;

    @FXML
    private TextField txtFieldSaveTo;

    @FXML
    private Button btnSaveImageByPath;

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

    @FXML
    protected void onSaveImage_clicked() {
        Optional<javafx.scene.image.Image> image = Optional.ofNullable(this.imgViewImageFromClipboard.getImage());

        if (image.isPresent()) {
            BufferedImage bufferedImage = ImageHelper.toBufferedImage(image.get());

            if (Objects.nonNull(bufferedImage)) {
                boolean success = ImageHelper.saveImageAsPNG(bufferedImage, txtFieldSaveTo.getText().trim());

                if (success) lblWelcome.setText("Image was saved! :)");
                else lblWelcome.setText("Image wasn't saved! :(");
            }
        }
    }
}
