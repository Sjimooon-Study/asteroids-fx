package asteroidsfx.weapon;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.data.IWeapon;
import asteroidsfx.common.services.IPostProcessingService;

@Component
public class WeaponProcessor implements IPostProcessingService {
    private final List<IWeapon> weapons = new ArrayList<>();

    @Override
    public void process(IContext context) {
        for (var weapon : weapons) {
            weapon.cool();
        }
    }

    public void register(IWeapon weapon) {
        weapons.add(weapon);
    }

    public void unregister(IWeapon weapon) {
        weapons.remove(weapon);
    }
}
