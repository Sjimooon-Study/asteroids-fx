module Player {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    exports asteroidsfx.player;

    opens asteroidsfx.player to org.mockito, spring.beans, spring.context, spring.core;
}
