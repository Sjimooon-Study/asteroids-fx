package asteroidsfx.weapon;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.data.IWeapon;

@Scope("prototype")
@Component
public class BulletFactory implements IWeapon, AutoCloseable {
    private static final int COOLDOWN = 30;

    private final WeaponProcessor weaponProcessor;

    private IEntity emittingEntity;
    private int cooldown = 0;

    public BulletFactory(WeaponProcessor weaponProcessor) {
        this.weaponProcessor = weaponProcessor;
        weaponProcessor.register(this);
    }

    @Override
    public void setEmittingEntity(IEntity entity) {
        emittingEntity = entity;
    }

    @Override
    public void fire(IContext context) {
        if (cooldown > 0) {
            return;
        }
        cooldown = COOLDOWN;

        var bullet = new BulletEntity();
        bullet.setX(emittingEntity.getX());
        bullet.setY(emittingEntity.getY());
        bullet.setRotation(emittingEntity.getRotation());
        bullet.accelerate(2);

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
