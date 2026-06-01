package asteroidsfx.saucers;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.*;

@Component
@Scope("prototype")
public class SaucerEntity extends Entity implements IWeaponized {
    private final IWeapon weapon;

    public SaucerEntity(IWeapon weapon) {
        setPolygonCoordinates(-5,-5, 0,-7, 0,-3, 10,0, 0,3, 0,7, -5,5);
        radius = 8;

        this.weapon = weapon;
        weapon.setEmittingMateriel(this);
    }

    @Override
    public void fireWeapon(IContext context) {
        weapon.fire(context);
    }

    @Override
    public Team getTeam() {
        return Team.SAUCER;
    }
}
