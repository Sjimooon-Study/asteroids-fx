import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.common.services.IPostProcessingService;
import asteroidsfx.common.services.IProcessingService;

module Core {
    requires javafx.graphics;
    requires spring.beans;
    requires spring.context;
    requires spring.core;
    requires spring.web;

    requires Common;

    opens asteroidsfx.app to javafx.graphics, spring.beans, spring.context, spring.core;

    uses IGameModuleService;
    uses IProcessingService;
    uses IPostProcessingService;
}
