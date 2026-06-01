package asteroidsfx.saucers;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IGameModuleService;

@Component
public class SaucersModule implements IGameModuleService {
    private final SaucerFactory factory;

    public SaucersModule(SaucerFactory factory) {
        this.factory = factory;
    }

    @Override
    public void start(IContext context) {
        for (int i = 0; i < 5; i++) {
            var saucer = factory.createSaucer();
            saucer.moveToRandomEdgeLocation(context.getDisplayInfo());
            context.getWorld().addEntity(saucer);
        }
    }

    @Override
    public void stop(IContext context) {
        // Remove saucers from the world.
        for (IEntity asteroid : context.getWorld().getEntities(SaucerEntity.class)) {
            context.getWorld().removeEntity(asteroid);
        }
    }
}
