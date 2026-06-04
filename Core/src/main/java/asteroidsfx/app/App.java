package asteroidsfx.app;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App extends Application {
    private static final AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
    
    public static void main(String[] args){
        System.out.println("Hello, AsteroidFX!");
        launch(App.class);
    }

    @Override
    public void start(Stage stage) {
        context.register(ModuleLayerConfiguration.class);
        context.scan("asteroidsfx");
        context.refresh();

        for (String beanName : context.getBeanDefinitionNames()) {
            System.out.println(beanName);
        }

        stage.setOnCloseRequest(event -> {
            Platform.exit();
            System.exit(0);
        });

        Game game = context.getBean(Game.class);
        game.show(stage);
        game.render();
    }
}
