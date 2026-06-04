module Player {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    exports asteroidsfx.player;
    exports asteroidsfx.split;

    provides asteroidsfx.common.services.IProcessingService with asteroidsfx.split.EntityProcessor;

    opens asteroidsfx.player to org.mockito, spring.beans, spring.context, spring.core;
    opens asteroidsfx.split to spring.beans, spring.context, spring.core;
}
