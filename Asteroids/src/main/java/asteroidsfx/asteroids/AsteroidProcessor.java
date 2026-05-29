package asteroidsfx.asteroids;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.data.IContext;
import asteroidsfx.common.services.IProcessingService;

@Component
public class AsteroidProcessor implements IProcessingService {
    @Override
    public void process(IContext context) {
        for (IEntity asteroid : context.getWorld().getEntities(AsteroidEntity.class)) {
            asteroid.move();

            var newX = asteroid.getX();
            if (newX < 0) {
                asteroid.setX(newX - context.getDisplayInfo().getDisplayWidth());
            }
            else {
                int displayWidth = context.getDisplayInfo().getDisplayWidth();
                if (newX > displayWidth) {
                    asteroid.setX(newX % displayWidth);
                }
            }

            var newY = asteroid.getY();
            if (newY < 0) {
                asteroid.setY(newY - context.getDisplayInfo().getDisplayHeight());
            }
            else {
                int displayHeight = context.getDisplayInfo().getDisplayHeight();
                if (newY > displayHeight) {
                    asteroid.setY(newY % displayHeight);
                }
            }
        }
    }
}
