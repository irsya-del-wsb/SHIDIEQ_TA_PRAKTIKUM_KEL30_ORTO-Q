package com.ta_orto_q;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/ta_orto_q/login.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Ortho-Q - Sistem Antrean Ortodontis");
        stage.setResizable(true);
        stage.setScene(scene);
        stage.setFullScreenExitHint("");
        stage.setFullScreen(true);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
