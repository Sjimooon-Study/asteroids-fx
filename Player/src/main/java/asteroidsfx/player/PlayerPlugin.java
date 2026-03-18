package asteroidsfx.player;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;
import asteroidsfx.common.services.IGamePluginService;

public class PlayerPlugin implements IGamePluginService {
    private Entity player;
    
    @Override
    public void start(GameData gameData, World world) {
        world.addEntity(new PlayerEntity(gameData));
    }

    @Override
    public void stop(GameData gameData, World world) {
        world.removeEntity(player);
    }
}
