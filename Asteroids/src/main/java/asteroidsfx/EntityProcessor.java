package asteroidsfx;

import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;
import asteroidsfx.common.services.IEntityProcessingService;

public class EntityProcessor implements IEntityProcessingService {
    @Override
    public void process(GameData gameData, World world) {
        System.out.println("Hello, I am Asteroids EntityProcessor");
    }
}
