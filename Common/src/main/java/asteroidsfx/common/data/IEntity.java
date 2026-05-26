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
    double getRotation();
    void setRotation(double rotation);
}
