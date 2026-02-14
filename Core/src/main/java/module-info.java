module Core {
    requires javafx.graphics;   
    requires spring.context;
    requires spring.core;
    requires spring.beans;
    exports dk.sdu.cbse.app;
    opens dk.sdu.cbse.app to javafx.graphics,spring.core;
}
