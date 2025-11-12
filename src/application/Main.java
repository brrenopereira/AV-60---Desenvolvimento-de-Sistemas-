package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage stage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        mudarCena("/gui/Cena1.fxml");
        stage.setTitle("AV 60 - Desenvolvimento de Sistemas");
        stage.show();
    }

    public static void mudarCena(String caminhoFXML) {
        try {
            Parent root = FXMLLoader.load(Main.class.getResource(caminhoFXML));
            Scene scene = new Scene(root);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Stage getStage() {
        return stage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

