import asteroidsfx.EntityProcessor;
import asteroidsfx.common.services.IEntityProcessingService;
import asteroidsfx.common.services.IGamePluginService;

module Asteriods {
    requires Common;
    provides IGamePluginService with asteroidsfx.asteroids.AsteroidsPlugin;
    provides IEntityProcessingService with asteroidsfx.asteroids.AsteroidProcessor, asteroidsfx.EntityProcessor;
}
