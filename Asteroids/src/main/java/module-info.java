import asteroidsfx.asteroids.AsteroidProcessor;
import asteroidsfx.asteroids.AsteroidsModule;

module Asteriods {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    exports asteroidsfx.asteroids;
    exports asteroidsfx.split;

    provides asteroidsfx.common.services.IGameModuleService with AsteroidsModule;
    provides asteroidsfx.common.services.IProcessingService with AsteroidProcessor, asteroidsfx.split.EntityProcessor;

    opens asteroidsfx.asteroids to spring.beans, spring.context, spring.core;
    opens asteroidsfx.split to spring.beans, spring.context, spring.core;
}
