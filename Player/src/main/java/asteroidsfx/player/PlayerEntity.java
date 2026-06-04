package asteroidsfx.player;

import asteroidsfx.common.data.*;

public class PlayerEntity extends Entity implements IWeaponized, IBreakable {
    private IWeapon weapon = null;

    public PlayerEntity() {
        setPolygonCoordinates(-5,-5,10,0,-5,5);
        radius = 8;
    }

    public void setWeapon(IWeapon weapon) {
        this.weapon = weapon;
        if (weapon == null) {
            return;
        }
        weapon.setEmittingMateriel(this);
    }

    @Override
    public void fireWeapon(IContext context) {
        if (weapon == null) {
            return;
        }

        weapon.fire(context);
    }

    @Override
    public void destroy(IContext context) {
        context.getWorld().removeEntity(this);
    }

    @Override
    public void onCollision(IEntity entity, IContext context) {
        if (entity instanceof IBreakable breakable) {
            breakable.destroy(context);
        }
        if (entity instanceof IProjectile) {
            setWeapon(null);
            context.getWorld().removeEntity(this);
        }
    }

    @Override
    public Team getTeam() {
        return Team.PLAYER;
    }
}
