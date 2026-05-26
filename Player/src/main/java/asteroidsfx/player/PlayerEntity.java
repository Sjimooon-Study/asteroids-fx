package asteroidsfx.player;

import asteroidsfx.common.data.DisplayInfo;
import asteroidsfx.common.data.Entity;

public class PlayerEntity extends Entity {
    public PlayerEntity(DisplayInfo displayInfo) {
        setPolygonCoordinates(-5,-5,10,0,-5,5);
        x = displayInfo.getDisplayWidth() / 2.;
        y = displayInfo.getDisplayHeight() / 2.;
        radius = 8;
    }
}
