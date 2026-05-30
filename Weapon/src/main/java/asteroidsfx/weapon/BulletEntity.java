package asteroidsfx.weapon;

import asteroidsfx.common.data.Entity;

public class BulletEntity extends Entity {
    public BulletEntity() {
        setPolygonCoordinates(4, -1, 4, 1, -4, 1, -4, -1);
        radius = 1;
    }
}
