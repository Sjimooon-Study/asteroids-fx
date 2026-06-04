package asteroidsfx.asteroids;

import java.util.Random;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import asteroidsfx.common.data.DisplayInfo;

@Component
public class AsteroidFactory implements ApplicationContextAware {
    private final Random rnd = new Random();

    private ApplicationContext applicationContext;

    public AsteroidEntity createAsteroid(DisplayInfo displayInfo) {
        int size = rnd.nextInt(10, 25);
        // Not possible (Spring hasn't scanned this package to discover AsteroidEntity):
        //var asteroid = applicationContext.getBean(AsteroidEntity.class);
        // We must create the asteroid manually.
        // We can't get an ApplicationEventPublisher, not even with getBean() using the ApplicationContext.
        // This means that we are unable to count up the score, when an asteriod is destroyed.
        var asteroid = new AsteroidEntity(null);
        asteroid.setPolygonCoordinates(generatePolygonCoordinates(size));
        asteroid.setRadius(size);

        asteroid.setX(rnd.nextInt(displayInfo.getDisplayWidth()));
        asteroid.setY(rnd.nextInt(displayInfo.getDisplayHeight()));

        asteroid.setRotation(rnd.nextInt(90));
        asteroid.setRotationalMovement(0.5 - rnd.nextDouble());

        var accelerationAmount = rnd.nextInt(2, 10);
        asteroid.accelerate(0.1 * accelerationAmount);

        return asteroid;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    private double [] generatePolygonCoordinates(double size) {
        double c1 = Math.cos(Math.PI * 2 / 5);
        double c2 = Math.cos(Math.PI / 5);
        double s1 = Math.sin(Math.PI * 2 / 5);
        double s2 = Math.sin(Math.PI * 4 / 5);

        double[] polygonCoordinates = new double[] {
                size, 0.0,
                size * c1, -1 * size * s1,
                -1 * size * c2, -1 * size * s2,
                -1 * size * c2, size * s2,
                size * c1, size * s1
        };

        for (int i = 0; i < polygonCoordinates.length; i++) {
            int change = rnd.nextInt(5) - 2;
            polygonCoordinates[i] += change;
        }

        return polygonCoordinates;
    }
}
