package asteroidsfx.player;

import java.util.UUID;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.services.IGameModuleService;

@Component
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
