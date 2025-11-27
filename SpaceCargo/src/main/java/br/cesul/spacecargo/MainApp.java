package br.cesul.spacecargo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Carrega o FXML
        URL url = getClass().getResource("/br/cesul/spacecargo/SpaceCargoView.fxml");
        Parent root = FXMLLoader.load(url);

        stage.setTitle("SpaceCargo Logistics - Prova B2");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}