package asteroidsfx.asteroids;

import asteroidsfx.common.data.*;

public class AsteroidEntity extends Entity implements IBreakable {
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

    @Override
    public void onCollision(IEntity entity, IContext context) {
        if (entity instanceof IProjectile projectile &&
            projectile.getTeam() == Team.PLAYER) {
            destroy(context);
        }
    }

    @Override
    public void destroy(IContext context) {
        context.getWorld().removeEntity(this);
    }
}
