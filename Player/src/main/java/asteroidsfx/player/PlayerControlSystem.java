package asteroidsfx.player;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.*;
import asteroidsfx.common.services.IProcessingService;

@Component
public class PlayerControlSystem implements IProcessingService {
    private static final double ACCELERATION = 0.05;

    private double movementX = 0;
    private double movementY = 0;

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
                double changeX = Math.cos(radians) * ACCELERATION;
                double changeY = Math.sin(radians) * ACCELERATION;

                movementX += changeX;
                movementY += changeY;
            }

            player.setX(player.getX() + movementX);
            player.setY(player.getY() + movementY);

            // if(context.getKeys().isDown(GameKeys.Key.SPACE)) {
            //     getBulletSPIs().stream().findFirst().ifPresent(
            //             spi -> {world.addEntity(spi.createBullet(player, context));}
            //     );
            // }

            if (player.getX() < 0) {
                player.setX(1);
                movementX = 0;
            }

            if (player.getX() > context.getDisplayInfo().getDisplayWidth()) {
                player.setX(context.getDisplayInfo().getDisplayWidth() - 1);
                movementX = 0;
            }

            if (player.getY() < 0) {
                player.setY(1);
                movementY = 0;
            }

            if (player.getY() > context.getDisplayInfo().getDisplayHeight()) {
                player.setY(context.getDisplayInfo().getDisplayHeight() - 1);
                movementY = 0;
            }
        }
    }
}
