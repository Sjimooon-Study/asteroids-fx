module Saucers {
    requires spring.beans;
    requires spring.context;
    requires spring.core;

    requires Common;

    opens asteroidsfx.saucers to spring.beans, spring.context, spring.core;
}
