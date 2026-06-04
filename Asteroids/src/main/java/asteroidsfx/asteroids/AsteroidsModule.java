package asteroidsfx.asteroids;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IGameModuleService;

@Component
public class AsteroidsModule implements IGameModuleService, ApplicationContextAware {
    private final AsteroidFactory factory;

    private ApplicationContext applicationContext;

    // Can't use DI; this is loaded with the ServiceLoader when placed in the "plugins" folder.
    public AsteroidsModule() {
        factory = new AsteroidFactory();
    }

    @Override
    public void start(IContext context) {
        for (int i = 0; i < 5; i++) {
            var asteroid = factory.createAsteroid(context.getDisplayInfo());
            asteroid.moveToRandomEdgeLocation(context.getDisplayInfo());
            context.getWorld().addEntity(asteroid);
        }
    }

    @Override
    public void stop(IContext context) {
        // Remove asteroid entities from the world.
        for (IEntity asteroid : context.getWorld().getEntities(AsteroidEntity.class)) {
            context.getWorld().removeEntity(asteroid);
        }
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
        factory.setApplicationContext(applicationContext);
    }
}
