package br.com.joaocarloslima;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.setTitle("Space Objects");

        try {
            String iconPath = "/br/com/joaocarloslima/images/icon.png";
            Image appIcon = new Image(App.class.getResourceAsStream(iconPath));
            stage.getIcons().add(appIcon);
        } catch (Exception e) {
            System.out.println("Erro ao carregar ícone da aplicação: " + e.getMessage());
        }

        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        String fxmlPath = "/br/com/joaocarloslima/" + fxml + ".fxml";
        URL fxmlUrl = App.class.getResource(fxmlPath);

        if (fxmlUrl == null) {
            throw new IOException("Não foi possível encontrar o FXML: " + fxmlPath);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}