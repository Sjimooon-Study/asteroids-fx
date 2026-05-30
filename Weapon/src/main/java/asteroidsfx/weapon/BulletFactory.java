package asteroidsfx.weapon;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IMateriel;
import asteroidsfx.common.data.IWeapon;

@Scope("prototype")
@Component
public class BulletFactory implements IWeapon, AutoCloseable {
    private static final int COOLDOWN = 30;

    private final WeaponProcessor weaponProcessor;

    private IMateriel emittingMateriel;
    private int cooldown = 0;

    public BulletFactory(WeaponProcessor weaponProcessor) {
        this.weaponProcessor = weaponProcessor;
        weaponProcessor.register(this);
    }

    @Override
    public void setEmittingMateriel(IMateriel materiel) {
        emittingMateriel = materiel;
    }

    @Override
    public void fire(IContext context) {
        if (cooldown > 0) {
            return;
        }
        cooldown = COOLDOWN;

        var bullet = new BulletEntity(emittingMateriel.getTeam());
        bullet.setX(emittingMateriel.getX());
        bullet.setY(emittingMateriel.getY());
        bullet.setRotation(emittingMateriel.getRotation());
        bullet.accelerate(emittingMateriel.getRadius());
        bullet.move();
        bullet.accelerate(2);
        bullet.move();

        context.getWorld().addEntity(bullet);
    }

    @Override
    public void cool() {
        if (cooldown > 0) {
            cooldown--;
        }
    }

    @Override
    public void close() {
        weaponProcessor.unregister(this);
    }
}
