package asteroidsfx.player;

import java.util.UUID;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.services.IGameModuleService;

public class PlayerModule implements IGameModuleService {
    private UUID playerEntityId;
    
    @Override
    public void start(IContext context) {
        playerEntityId = context.getWorld().addEntity(new PlayerEntity(context.getDisplayInfo()));
    }

    @Override
    public void stop(IContext context) {
        context.getWorld().removeEntity(playerEntityId);
    }
}
