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
            double changeX = Math.cos(Math.toRadians(asteroid.getRotation()));
            double changeY = Math.sin(Math.toRadians(asteroid.getRotation()));

            double newX = asteroid.getX() + changeX * 0.5;
            double newY = asteroid.getY() + changeY * 0.5;

            if (newX < 0) {
                newX = newX - context.getDisplayInfo().getDisplayWidth();
            }
            else {
                int displayWidth = context.getDisplayInfo().getDisplayWidth();
                if (newX > displayWidth) {
                    newX = newX % displayWidth;
                }
            }

            if (newY < 0) {
                newY = newY - context.getDisplayInfo().getDisplayHeight();
            }
            else {
                int displayHeight = context.getDisplayInfo().getDisplayHeight();
                if (newY > displayHeight) {
                    newY = newY % displayHeight;
                }
            }
                
            asteroid.setX(newX);
            asteroid.setY(newY);
        }
    }
}
