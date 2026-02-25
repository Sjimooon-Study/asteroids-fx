package asteroidsfx.common.services;

import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;

public interface IGamePluginService {
    void start(GameData gameData, World world);
    void stop(GameData gameData, World world);
}
