import asteroidsfx.common.services.IProcessingService;
import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.player.PlayerModule;

module Player {
    requires Common;

    provides IGameModuleService with PlayerModule;
    provides IProcessingService with asteroidsfx.player.PlayerControlSystem;

    opens asteroidsfx.player to org.mockito;

    exports asteroidsfx.player;
}
