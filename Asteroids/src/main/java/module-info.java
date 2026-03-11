import asteroidsfx.common.services.IEntityProcessingService;
import asteroidsfx.common.services.IGamePluginService;

module Asteriods {
    requires Common;
    provides IGamePluginService with asteroidsfx.asteroids.AsteroidsPlugin;
    provides IEntityProcessingService with asteroidsfx.asteroids.AsteroidProcessor;
}
