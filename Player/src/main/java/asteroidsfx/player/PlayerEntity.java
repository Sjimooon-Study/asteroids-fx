package asteroidsfx.player;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.GameData;

public class PlayerEntity extends Entity {
    public PlayerEntity(GameData gameData) {
        this.setPolygonCoordinates(-5,-5,10,0,-5,5);
        this.setX(gameData.getDisplayWidth() / 2);
        this.setY(gameData.getDisplayHeight() / 2);
        this.setRadius(8);
    }
}
