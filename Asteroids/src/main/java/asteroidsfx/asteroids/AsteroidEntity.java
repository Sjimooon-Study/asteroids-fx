package asteroidsfx.asteroids;

import java.util.Random;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.GameData;

public class AsteroidEntity extends Entity {
    public AsteroidEntity(GameData gameData) {
        Random rnd = new Random();
        int size = rnd.nextInt(10) + 5;
        this.setPolygonCoordinates(size, -size, -size, -size, -size, size, size, size);
        this.setX(0);
        this.setY(0);
        this.setRadius(size);
        this.setRotation(rnd.nextInt(90));
    }
}
