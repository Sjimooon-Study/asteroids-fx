package asteroidsfx.app;

import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App extends Application {
    public static void main(String[] args){
        System.out.println("Hello, AsteroidFX!");
        launch(App.class);
    }

    @Override
    public void start(Stage stage) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ModuleConfig.class);

        for (String beanName : ctx.getBeanDefinitionNames()) {
            System.out.println(beanName);
        }
        
        Game game = ctx.getBean(Game.class);
        game.start(stage);
        game.render();    
    }
}
