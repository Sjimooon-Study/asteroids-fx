module Asteriods {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    exports asteroidsfx.asteroids;

    opens asteroidsfx.asteroids to spring.core,spring.beans,spring.context;
}
