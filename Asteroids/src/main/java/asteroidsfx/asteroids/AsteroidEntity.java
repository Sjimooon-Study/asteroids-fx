package asteroidsfx.asteroids;

import java.util.Random;

import asteroidsfx.common.data.Entity;

public class AsteroidEntity extends Entity {
    public AsteroidEntity() {
        Random rnd = new Random();
        int size = rnd.nextInt(10) + 5;
        this.setPolygonCoordinates(size, -size, -size, -size, -size, size, size, size);
        this.setX(0);
        this.setY(0);
        radius = size;
        this.setRotation(rnd.nextInt(90));
    }
}
