package asteroidsfx.asteroids;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IGameModuleService;

@Component
public class AsteroidsModule implements IGameModuleService {
    private final AsteroidFactory factory;

    public AsteroidsModule(AsteroidFactory factory) {
        this.factory = factory;
    }

    @Override
    public void start(IContext context) {
        for (int i = 0; i < 5; i++) {
            context.getWorld().addEntity(factory.createAsteroid(context.getDisplayInfo()));
        }
    }

    @Override
    public void stop(IContext context) {
        // Remove asteroid entities from the world.
        for (IEntity asteroid : context.getWorld().getEntities(AsteroidEntity.class)) {
            context.getWorld().removeEntity(asteroid);
        }
    }
}
