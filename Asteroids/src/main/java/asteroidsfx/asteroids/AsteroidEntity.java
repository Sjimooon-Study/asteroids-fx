package asteroidsfx.asteroids;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.*;
import asteroidsfx.common.events.AddScoreEvent;

@Component
@Scope("prototype")
public class AsteroidEntity extends Entity implements IBreakable {
    private final ApplicationEventPublisher applicationEventPublisher;

    private double rotationalMovement;

    public AsteroidEntity(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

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
            applicationEventPublisher.publishEvent(new AddScoreEvent(this, 1));
        }
        if (entity instanceof IMateriel materiel &&
            entity instanceof IBreakable breakable &&
            materiel.getTeam() == Team.PLAYER) {
            breakable.destroy(context);
        }
    }

    @Override
    public void destroy(IContext context) {
        context.getWorld().removeEntity(this);
    }
}
