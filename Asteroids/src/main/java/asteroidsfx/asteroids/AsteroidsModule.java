package asteroidsfx.asteroids;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IGameModuleService;

@Component
public class AsteroidsModule implements IGameModuleService {
    @Override
    public void start(IContext context) {
        context.getWorld().addEntity(new AsteroidEntity());
    }

    @Override
    public void stop(IContext context) {
        // Remove asteroid entities from the world.
        for (IEntity asteroid : context.getWorld().getEntities(AsteroidEntity.class)) {
            context.getWorld().removeEntity(asteroid);
        }
    }
}
