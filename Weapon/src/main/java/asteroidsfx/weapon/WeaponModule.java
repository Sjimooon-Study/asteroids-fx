package asteroidsfx.weapon;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IGameModuleService;

@Component
public class WeaponModule implements IGameModuleService {
    @Override
    public void start(IContext context) { }

    @Override
    public void stop(IContext context) {
        for (IEntity bullet : context.getWorld().getEntities(BulletEntity.class)) {
            context.getWorld().removeEntity(bullet);
        }
    }
}
