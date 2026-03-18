import asteroidsfx.common.services.IEntityProcessingService;
import asteroidsfx.common.services.IGamePluginService;

module Player {
    requires Common;
    provides IGamePluginService with asteroidsfx.player.PlayerPlugin;
    provides IEntityProcessingService with asteroidsfx.player.PlayerControlSystem, asteroidsfx.EntityProcessor;
    exports asteroidsfx.player;
}
