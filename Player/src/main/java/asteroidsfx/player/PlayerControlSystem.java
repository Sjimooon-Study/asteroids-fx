package asteroidsfx.player;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.*;
import asteroidsfx.common.services.IProcessingService;

@Component
public class PlayerControlSystem implements IProcessingService {
    @Override
    public void process(IContext context) {
        for (IEntity player : context.getWorld().getEntities(PlayerEntity.class)) {
            if (context.getKeys().isDown(GameKeys.Key.LEFT)) {
                player.setRotation(player.getRotation() - 5);
            }

            if (context.getKeys().isDown(GameKeys.Key.RIGHT)) {
                player.setRotation(player.getRotation() + 5);
            }

            if (context.getKeys().isDown(GameKeys.Key.UP)) {
                double radians = Math.toRadians(player.getRotation());
                double changeX = Math.cos(radians);
                double changeY = Math.sin(radians);
                player.setX(player.getX() + changeX);
                player.setY(player.getY() + changeY);
            }

            // if(context.getKeys().isDown(GameKeys.Key.SPACE)) {
            //     getBulletSPIs().stream().findFirst().ifPresent(
            //             spi -> {world.addEntity(spi.createBullet(player, context));}
            //     );
            // }

            if (player.getX() < 0) {
                player.setX(1);
            }

            if (player.getX() > context.getDisplayInfo().getDisplayWidth()) {
                player.setX(context.getDisplayInfo().getDisplayWidth() - 1);
            }

            if (player.getY() < 0) {
                player.setY(1);
            }

            if (player.getY() > context.getDisplayInfo().getDisplayHeight()) {
                player.setY(context.getDisplayInfo().getDisplayHeight() - 1);
            }
        }
    }
}
