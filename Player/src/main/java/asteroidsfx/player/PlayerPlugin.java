package asteroidsfx.player;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;
import asteroidsfx.common.services.IGamePluginService;

public class PlayerPlugin implements IGamePluginService {
    private Entity player;
    
    @Override
    public void start(GameData gameData, World world) {
        player = createPlayerShip(gameData);
        world.addEntity(player);
    }

    @Override
    public void stop(GameData gameData, World world) {
        world.removeEntity(player);
    }

    private Entity createPlayerShip(GameData gameData) {
        Entity playerShip = new PlayerEntity();
        playerShip.setPolygonCoordinates(-5,-5,10,0,-5,5);
        playerShip.setX(gameData.getDisplayWidth() / 2);
        playerShip.setY(gameData.getDisplayHeight() / 2);
        playerShip.setRadius(8);

        return playerShip;
    }
}
