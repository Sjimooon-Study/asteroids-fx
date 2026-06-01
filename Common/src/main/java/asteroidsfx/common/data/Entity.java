package asteroidsfx.common.data;

import java.util.Random;
import java.util.UUID;

public abstract class Entity implements IEntity {
    private static final double ACCELERATION = 0.05;

    private final UUID id = UUID.randomUUID();

    protected double radius;
    protected double x = 0;
    protected double y = 0;
    protected double movementX = 0;
    protected double movementY = 0;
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
    public double getMovementX() {
        return movementX;
    }

    @Override
    public void setMovementX(double x) {
        movementX = x;
    }

    @Override
    public double getMovementY() {
        return movementY;
    }

    @Override
    public void setMovementY(double y) {
        movementY = y;
    }

    @Override
    public double getRotation() {
        return rotation;
    }

    @Override
    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    @Override
    public void accelerate() {
        this.accelerate(ACCELERATION);
    }

    @Override
    public void accelerate(double acceleration) {
        double radians = Math.toRadians(rotation);
        double changeX = Math.cos(radians) * acceleration;
        double changeY = Math.sin(radians) * acceleration;

        movementX += changeX;
        movementY += changeY;
    }

    @Override
    public void move() {
        setX(getX() + movementX);
        setY(getY() + movementY);
    }

    public void moveToRandomEdgeLocation(DisplayInfo displayInfo) {
        Random rnd = new Random();
        switch (rnd.nextInt(4)) {
            case 0:
                setX(rnd.nextInt(displayInfo.getDisplayWidth()));
                setY(0);
                break;
            case 1:
                setX(rnd.nextInt(displayInfo.getDisplayWidth()));
                setY(displayInfo.getDisplayHeight());
                break;
            case 2:
                setX(0);
                setY(rnd.nextInt(displayInfo.getDisplayHeight()));
                break;
            case 3:
            default:
                setX(displayInfo.getDisplayWidth());
                setY(rnd.nextInt(displayInfo.getDisplayHeight()));
                break;
        }
    }
}
