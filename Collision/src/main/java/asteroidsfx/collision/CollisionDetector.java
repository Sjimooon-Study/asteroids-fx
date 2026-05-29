package asteroidsfx.collision;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IPostProcessingService;

@Component
public class CollisionDetector implements IPostProcessingService {
    @Override
    public void process(IContext context) {
        // For each entity; check if it collides with any other entity.
        for (IEntity entity1 : context.getWorld().getEntities()) {
            for (IEntity entity2 : context.getWorld().getEntities()) {
                // Skip the entity itself.
                if (entity1.getId() == entity2.getId()) {
                    continue;
                }

                // Remove colliding entities.
                if (isColliding(entity1, entity2)) {
                    context.getWorld().removeEntity(entity1);
                    context.getWorld().removeEntity(entity2);
                }
            }
        }
    }

    private boolean isColliding(IEntity entity1, IEntity entity2) {
        var dx = entity1.getX() - entity2.getX();
        var dy = entity1.getY() - entity2.getY();
        var distance = Math.sqrt(dx * dx + dy * dy);

        return distance < (entity1.getRadius() + entity2.getRadius());
    }
}
