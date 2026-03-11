package asteroidsfx.asteroids;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;
import asteroidsfx.common.services.IEntityProcessingService;

public class AsteroidProcessor implements IEntityProcessingService {
    @Override
    public void process(GameData gameData, World world) {
        for (Entity asteroid : world.getEntities(AsteroidEntity.class)) {
            double changeX = Math.cos(Math.toRadians(asteroid.getRotation()));
            double changeY = Math.sin(Math.toRadians(asteroid.getRotation()));

            double newX = asteroid.getX() + changeX * 0.5;
            double newY = asteroid.getY() + changeY * 0.5;

            if (newX < 0) {
                newX = newX - gameData.getDisplayWidth();
            }
            else {
                int displayWidth = gameData.getDisplayWidth();
                if (newX > displayWidth) {
                    newX = newX % displayWidth;
                }
            }

            if (newY < 0) {
                newY = newY - gameData.getDisplayHeight();
            }
            else {
                int displayHeight = gameData.getDisplayHeight();
                if (newY > displayHeight) {
                    newY = newY % displayHeight;
                }
            }
                
            asteroid.setX(newX);
            asteroid.setY(newY);
        }
    }
}
