package asteroidsfx.weapon;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.DisplayInfo;
import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IProcessingService;

@Component
public class BulletProcessor implements IProcessingService {
    @Override
    public void process(IContext context) {
        for (IEntity bullet : context.getWorld().getEntities(BulletEntity.class)) {
            bullet.move();

            if (outOfBounds(bullet, context.getDisplayInfo())) {
                context.getWorld().removeEntity(bullet);
            }
        }
    }

    private boolean outOfBounds(IEntity entity, DisplayInfo displayInfo) {
        return entity.getX() < 0 ||
                entity.getX() > displayInfo.getDisplayWidth() ||
                entity.getY() < 0 ||
                entity.getY() > displayInfo.getDisplayHeight();
    }
}
