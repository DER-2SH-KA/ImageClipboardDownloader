package ru.der2shka;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Launcher extends Application {

    public final void launchApp() {
        Application.launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Button btn = new Button("Click me!");

        Scene scene = new Scene(btn);

        stage.setScene(scene);

        stage.show();
    }
}
