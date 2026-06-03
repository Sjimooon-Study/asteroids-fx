package asteroidsfx.saucers;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IEntity;
import asteroidsfx.common.services.IProcessingService;

import java.util.*;

@Component
public class SaucerControlSystem implements IProcessingService {
    private final Random rnd = new Random();

    private Map<UUID, Integer> turning = new HashMap<>();

    @Override
    public void process(IContext context) {
        for (IEntity entity : context.getWorld().getEntities(SaucerEntity.class)) {
            SaucerEntity saucer = (SaucerEntity) entity;

            if (turning.containsKey(saucer.getId())) {
                int value = turning.get(saucer.getId());
                if (value > 0) {
                    saucer.setRotation(saucer.getRotation() + 2);
                    value--;
                } else {
                    saucer.setRotation(saucer.getRotation() - 2);
                    value++;
                }

                // Remove when reached 0 (from either > 0 or < 0).
                if (value == 0) {
                    turning.remove(saucer.getId());
                } else {
                    turning.replace(saucer.getId(), value);
                }
            } else {
                // Random jittery rotation.
                saucer.setRotation(saucer.getRotation() + (Math.random() - 0.5) * 10);

                // Small change to start making a long turn in either direction.
                if (Math.random() < 0.01) {
                    if (rnd.nextBoolean()) {
                        turning.putIfAbsent(saucer.getId(), rnd.nextInt(40, 100));
                    } else {
                        turning.putIfAbsent(saucer.getId(), -rnd.nextInt(40, 100));
                    }
                }
            }

            saucer.setMovementX(0);
            saucer.setMovementY(0);
            saucer.accelerate(1);
            saucer.move();

            // Random bullet firing (low probability).
            if (Math.random() < 0.005) { // 0.5% chance per frame to fire.
                saucer.fireWeapon(context);
            }

            // Wrap around screen edges.
            if (saucer.getX() < 0) {
                saucer.setX(context.getDisplayInfo().getDisplayWidth() - 1);
            }
            if (saucer.getX() > context.getDisplayInfo().getDisplayWidth()) {
                saucer.setX(1);
            }
            if (saucer.getY() < 0) {
                saucer.setY(context.getDisplayInfo().getDisplayHeight() - 1);
            }
            if (saucer.getY() > context.getDisplayInfo().getDisplayHeight()) {
                saucer.setY(1);
            }
        }
    }
}
