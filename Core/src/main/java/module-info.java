module Core {
    requires Common;
    requires Player;
    requires javafx.graphics;
    requires spring.context;
    requires spring.core;
    requires spring.beans;
    exports dk.sdu.cbse.app;
    opens dk.sdu.cbse.app to javafx.graphics,spring.core;
    uses dk.sdu.cbse.common.services.IGamePluginService;
    uses dk.sdu.cbse.common.services.IEntityProcessingService;
    uses dk.sdu.cbse.common.services.IPostEntityProcessingService;
}
