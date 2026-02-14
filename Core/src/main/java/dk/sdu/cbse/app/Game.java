package dk.sdu.cbse.app;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Game {
    private final Pane gameWindow = new Pane();

    public void start(Stage stage) {
        gameWindow.setPrefSize(800, 600);
        Scene scene = new Scene(gameWindow);
        
        stage.setTitle("AsteroidFX");
        stage.setScene(scene);
        stage.show();
    }

    public void render() {
        System.out.println("Rendering game...");
    }
}
