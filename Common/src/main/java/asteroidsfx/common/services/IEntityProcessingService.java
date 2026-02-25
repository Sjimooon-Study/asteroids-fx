package asteroidsfx.common.services;

import asteroidsfx.common.data.GameData;
import asteroidsfx.common.data.World;

public interface IEntityProcessingService {
    /**
     *
     *
     *
     * @param gameData
     * @param world
     * @throws
     */
    void process(GameData gameData, World world);
}
