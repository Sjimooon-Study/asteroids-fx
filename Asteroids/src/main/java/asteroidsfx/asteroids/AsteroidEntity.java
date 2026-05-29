package asteroidsfx.asteroids;

import asteroidsfx.common.data.Entity;

public class AsteroidEntity extends Entity {
    private double rotationalMovement;

    public void setPolygonCoordinates(double... coordinates){
        super.setPolygonCoordinates(coordinates);
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setRotationalMovement(double rotationalMovement) {
        this.rotationalMovement = rotationalMovement;
    }

    @Override
    public void move() {
        super.move();
        super.setRotation(rotation + rotationalMovement);
    }
}
