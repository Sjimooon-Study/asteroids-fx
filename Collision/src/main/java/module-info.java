module Collision {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    exports asteroidsfx.collision;

    opens asteroidsfx.collision to spring.beans, spring.context, spring.core;
}
