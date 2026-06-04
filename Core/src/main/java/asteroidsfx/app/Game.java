package asteroidsfx.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import asteroidsfx.common.data.*;
import asteroidsfx.common.events.AddScoreEvent;
import asteroidsfx.common.services.IProcessingService;
import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.common.services.IPostProcessingService;

@Component
public class Game implements AutoCloseable {
    private final IContext context = new Context();
    private final List<IGameModuleService> gameModuleServices;
    private final List<IProcessingService> processingServices;
    private final List<IPostProcessingService> postProcessingServices;

    private final Pane gameWindow = new Pane();
    private final Text scoreText = new Text();
    private final Map<IEntity, Polygon> polygons = new ConcurrentHashMap<>();

    private final RestClient restClient;

    private int score = 0;
    private boolean isClosed = false;

    Game(Optional<List<IGameModuleService>> gameModuleServices,
         Optional<List<IProcessingService>> processingServices,
         Optional<List<IPostProcessingService>> postProcessingServices,
         RestClient restClient) {
        // The service collections are optional so that the Core can start even without any services being resolved.
        // This will be the case if, e.g. not having any modules that provide postprocessing services.
        this.gameModuleServices = gameModuleServices.orElse(new ArrayList<>());
        this.processingServices = processingServices.orElse(new ArrayList<>());
        this.postProcessingServices = postProcessingServices.orElse(new ArrayList<>());
        this.restClient = restClient;
    }

    public void show(Stage stage) {
        gameWindow.setPrefSize(800, 600);

        scoreText.setX(10);
        scoreText.setY(20);
        setScoreText();
        gameWindow.getChildren().add(scoreText);

        Scene scene = new Scene(gameWindow);
        scene.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.LEFT)) {
                context.getKeys().setKey(GameKeys.Key.LEFT, true);
            }
            if (event.getCode().equals(KeyCode.RIGHT)) {
                context.getKeys().setKey(GameKeys.Key.RIGHT, true);
            }
            if (event.getCode().equals(KeyCode.UP)) {
                context.getKeys().setKey(GameKeys.Key.UP, true);
            }
            if (event.getCode().equals(KeyCode.SPACE)) {
                context.getKeys().setKey(GameKeys.Key.SPACE, true);
            }
        });
        scene.setOnKeyReleased(event -> {
            if (event.getCode().equals(KeyCode.LEFT)) {
                context.getKeys().setKey(GameKeys.Key.LEFT, false);
            }
            if (event.getCode().equals(KeyCode.RIGHT)) {
                context.getKeys().setKey(GameKeys.Key.RIGHT, false);
            }
            if (event.getCode().equals(KeyCode.UP)) {
                context.getKeys().setKey(GameKeys.Key.UP, false);
            }
            if (event.getCode().equals(KeyCode.SPACE)) {
                context.getKeys().setKey(GameKeys.Key.SPACE, false);
            }
        });

        // Trigger startup of game modules.
        for (IGameModuleService gameModuleService : gameModuleServices) {
            gameModuleService.start(context);
        }

        // Create entity polygons for initial entities.
        for (IEntity entity : context.getWorld().getEntities()) {
            Polygon polygon = new Polygon(entity.getPolygonCoordinates());
            polygons.put(entity, polygon);
            gameWindow.getChildren().add(polygon);
        }
        
        stage.setTitle("AsteroidFX");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void close() {
        if (isClosed)
            return;
        isClosed = true;

        // Trigger shutdown of game modules.
        for (IGameModuleService gameModuleService : gameModuleServices) {
            gameModuleService.stop(context);
        }
    }

    public void render() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                draw();
                context.getKeys().update();
            }
        }.start();
    }

    @EventListener
    public void handleAddScore(AddScoreEvent event) {
        score += event.getScoreToAdd();
        setScoreText();
        restClient.get().uri("/score?points=" + event.getScoreToAdd());
    }

    /**
     * Execute a full processing cycle.
     */
    private void update() {
        processingServices.forEach(item -> item.process(context));
        postProcessingServices.forEach(item -> item.process(context));
    }

    /**
     * Draw entity polygons in the game window.
     */
    private void draw() {
        // Remove entity polygons that are no longer present in the world.
        polygons.keySet().forEach(entity -> {
            if (!context.getWorld().getEntities().contains(entity)) {
                Polygon removedPolygon = polygons.get(entity);
                polygons.remove(entity);
                gameWindow.getChildren().remove(removedPolygon);
            }
        });

        // Update position and orientation of all entities.
        context.getWorld().getEntities().forEach(entity -> {
            Polygon polygon = polygons.get(entity);
            if (polygon == null) {
                polygon = new Polygon(entity.getPolygonCoordinates());
                polygons.put(entity, polygon);
                gameWindow.getChildren().add(polygon);
            }
            polygon.setTranslateX(entity.getX());
            polygon.setTranslateY(entity.getY());
            polygon.setRotate(entity.getRotation());
        });
    }

    private void setScoreText() {
        scoreText.setText("Score: " + score);
    }
}
