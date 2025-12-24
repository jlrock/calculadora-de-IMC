package com.calculadora_imc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        System.out.println(
            App.class.getResource("/com/calculadora_imc/view/telaPrincipal.fxml")
        );

        FXMLLoader loader = new FXMLLoader(
            App.class.getResource("/com/calculadora_imc/view/telaPrincipal.fxml")
        );

        Scene scene = new Scene(loader.load(), 640, 480);
        stage.setScene(scene);
        stage.show();
    }


    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/com/calculadora_imc/view/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch(args);
    }

}