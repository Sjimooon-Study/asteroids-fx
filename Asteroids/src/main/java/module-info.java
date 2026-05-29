import asteroidsfx.asteroids.AsteroidsModule;
import asteroidsfx.asteroids.AsteroidProcessor;
import asteroidsfx.common.services.IProcessingService;
import asteroidsfx.common.services.IGameModuleService;

module Asteriods {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    provides IGameModuleService with AsteroidsModule;
    provides IProcessingService with AsteroidProcessor;

    exports asteroidsfx.asteroids;

    opens asteroidsfx.asteroids to org.mockito, spring.beans, spring.context, spring.core;
}
