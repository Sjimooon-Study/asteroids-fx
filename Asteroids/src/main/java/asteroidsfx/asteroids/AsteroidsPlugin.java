package asteroidsfx.asteroids;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;
import asteroidsfx.common.services.IGamePluginService;

public class AsteroidsPlugin implements IGamePluginService {
    @Override
    public void start(GameData gameData, World world) {
        world.addEntity(new AsteroidEntity(gameData));
    }

    @Override
    public void stop(GameData gameData, World world) {
        // Remove asteroids entities from the world.
        for (Entity asteroid : world.getEntities(AsteroidEntity.class)) {
            world.removeEntity(asteroid);
        }
    }
}
