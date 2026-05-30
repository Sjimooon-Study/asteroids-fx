package asteroidsfx.player;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IWeapon;

public class PlayerEntity extends Entity {
    private IWeapon weapon = null;

    public PlayerEntity() {
        setPolygonCoordinates(-5,-5,10,0,-5,5);
        radius = 8;
    }

    public void setWeapon(IWeapon weapon) {
        this.weapon = weapon;
        weapon.setEmittingEntity(this);
    }

    public void fireWeapon(IContext context) {
        if (weapon == null) {
            return;
        }

        weapon.fire(context);
    }
}
