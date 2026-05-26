package asteroidsfx.app;

import asteroidsfx.common.data.*;

public class Context implements IContext {
    private final IWorld world = new World();
    private final GameKeys gameKeys = new GameKeys();
    private final DisplayInfo displayInfo = new DisplayInfo();

    @Override
    public IWorld getWorld() {
        return world;
    }

    @Override
    public GameKeys getKeys() {
        return gameKeys;
    }

    @Override
    public DisplayInfo getDisplayInfo() {
        return displayInfo;
    }
}
