package asteroidsfx.weapon;

import asteroidsfx.common.data.Entity;
import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.data.IProjectile;
import asteroidsfx.common.data.Team;

public class BulletEntity extends Entity implements IProjectile {
    private final Team team;

    public BulletEntity(Team weapon) {
        this.team = weapon;
        setPolygonCoordinates(4, -1, 4, 1, -4, 1, -4, -1);
        radius = 1;
    }

    @Override
    public void onCollision(IEntity entity, IContext context) {
        context.getWorld().removeEntity(this);
    }

    @Override
    public Team getTeam() {
        return team;
    }
}
