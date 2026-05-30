module Weapon {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    exports asteroidsfx.weapon;

    opens asteroidsfx.weapon to spring.core,spring.beans,spring.context;
}
