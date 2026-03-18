module Core {
    requires javafx.graphics;
    requires spring.context;
    requires spring.core;
    requires spring.beans;

    requires Common;

    opens asteroidsfx.app to javafx.graphics,spring.core,spring.context,spring.beans;

    uses asteroidsfx.common.services.IGamePluginService;
    uses asteroidsfx.common.services.IEntityProcessingService;
    uses asteroidsfx.common.services.IPostEntityProcessingService;
}
