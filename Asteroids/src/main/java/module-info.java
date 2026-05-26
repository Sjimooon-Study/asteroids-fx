import asteroidsfx.asteroids.AsteroidsModule;
import asteroidsfx.common.services.IProcessingService;
import asteroidsfx.common.services.IGameModuleService;

module Asteriods {
    requires Common;
    provides IGameModuleService with AsteroidsModule;
    provides IProcessingService with asteroidsfx.asteroids.AsteroidProcessor;
}
