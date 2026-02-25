module Core {
    requires Common;
    requires Player;
    requires javafx.graphics;
    requires spring.context;
    requires spring.core;
    requires spring.beans;
    exports asteroidsfx.app;
    opens asteroidsfx.app to javafx.graphics,spring.core;
    uses asteroidsfx.common.services.IGamePluginService;
    uses asteroidsfx.common.services.IEntityProcessingService;
    uses asteroidsfx.common.services.IPostEntityProcessingService;
}
