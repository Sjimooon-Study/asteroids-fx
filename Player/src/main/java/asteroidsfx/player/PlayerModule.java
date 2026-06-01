package asteroidsfx.player;

import java.util.Optional;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IWeapon;
import asteroidsfx.common.services.IGameModuleService;

@Component
public class PlayerModule implements IGameModuleService {
    private final PlayerEntity playerEntity = new PlayerEntity();
    private final IWeapon weapon;

    public PlayerModule(Optional<IWeapon> weapon) {
        this.weapon = weapon.orElse(null);
    }
    
    @Override
    public void start(IContext context) {
        playerEntity.setX(context.getDisplayInfo().getDisplayWidth() / 2.);
        playerEntity.setY(context.getDisplayInfo().getDisplayHeight() / 2.);
        if (weapon != null) {
            playerEntity.setWeapon(weapon);
        }
        context.getWorld().addEntity(playerEntity);
    }

    @Override
    public void stop(IContext context) {
        context.getWorld().removeEntity(playerEntity);
    }
}
