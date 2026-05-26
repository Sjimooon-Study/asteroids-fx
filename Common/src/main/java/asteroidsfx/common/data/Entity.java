package asteroidsfx.common.data;

import java.util.UUID;

public abstract class Entity implements IEntity {
    private final UUID id = UUID.randomUUID();

    protected double radius;
    protected double x;
    protected double y;
    protected double rotation;

    private double[] polygonCoordinates;

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public double[] getPolygonCoordinates() {
        return polygonCoordinates;
    }

    protected void setPolygonCoordinates(double... coordinates) {
        polygonCoordinates = coordinates;
    }

    @Override
    public double getRadius() {
        return radius;
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public void setX(double x) {
        this.x = x;
    }

    @Override
    public double getY() {
        return y;
    }

    @Override
    public void setY(double y) {
        this.y = y;
    }

    @Override
    public double getRotation() {
        return rotation;
    }

    @Override
    public void setRotation(double rotation) {
        this.rotation = rotation;
    }
}
