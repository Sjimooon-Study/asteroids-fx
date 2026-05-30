package asteroidsfx.common.data;

import java.util.UUID;

public interface IEntity {
    UUID getId();
    double[] getPolygonCoordinates();
    double getRadius();

    double getX();
    void setX(double x);

    double getY();
    void setY(double y);

    double getMovementX();
    void setMovementX(double x);

    double getMovementY();
    void setMovementY(double y);

    double getRotation();
    void setRotation(double rotation);

    void accelerate();
    void accelerate(double acceleration);
    void move();

    default void onCollision(IEntity entity, IContext context) { }
}
