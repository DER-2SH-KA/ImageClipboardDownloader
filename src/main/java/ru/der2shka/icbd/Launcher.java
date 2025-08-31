package ru.der2shka.icbd;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Launcher extends Application {

    public final void launchApp() {
        Application.launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                Launcher.class.getResource("main-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("Image Clipboard Downloader");
        stage.setMinWidth(480.0);
        stage.setMinHeight(360.0);

        stage.setScene(scene);
        stage.show();
    }
}
