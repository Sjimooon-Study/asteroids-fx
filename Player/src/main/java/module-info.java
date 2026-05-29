import asteroidsfx.common.services.IProcessingService;
import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.player.PlayerModule;
import asteroidsfx.player.PlayerControlSystem;

module Player {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    provides IGameModuleService with PlayerModule;
    provides IProcessingService with PlayerControlSystem;

    exports asteroidsfx.player;

    opens asteroidsfx.player to org.mockito, spring.beans, spring.context, spring.core;
}
