module Common {
    requires spring.context;

    exports asteroidsfx.common.data;
    exports asteroidsfx.common.events;
    exports asteroidsfx.common.services;

    opens asteroidsfx.common.events to spring.context;
}
