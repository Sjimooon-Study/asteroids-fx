import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.common.services.IPostProcessingService;
import asteroidsfx.common.services.IProcessingService;

module Core {
    requires javafx.graphics;
    requires spring.context;
    requires spring.core;
    requires spring.beans;

    requires Common;

    opens asteroidsfx.app to javafx.graphics,spring.core,spring.context,spring.beans;

    uses IGameModuleService;
    uses IProcessingService;
    uses IPostProcessingService;
}
