package asteroidsfx.saucers;

import java.util.Optional;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.*;

@Component
@Scope("prototype")
public class SaucerEntity extends Entity implements IWeaponized {
    private final IWeapon weapon;

    public SaucerEntity(Optional<IWeapon> weapon) {
        setPolygonCoordinates(-5,-5, 0,-7, 0,-3, 10,0, 0,3, 0,7, -5,5);
        radius = 8;

        if (weapon.isPresent()) {
            this.weapon = weapon.get();
            this.weapon.setEmittingMateriel(this);
        } else {
            this.weapon = null;
        }
    }

    @Override
    public void fireWeapon(IContext context) {
        if (weapon == null) {
            return;
        }

        weapon.fire(context);
    }

    @Override
    public Team getTeam() {
        return Team.SAUCER;
    }
}
