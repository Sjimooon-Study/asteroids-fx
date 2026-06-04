package asteroidsfx.split;

import org.springframework.stereotype.Component;

import asteroidsfx.common.data.IContext;
import asteroidsfx.common.services.IProcessingService;

@Component
public class EntityProcessor implements IProcessingService {
    @Override
    public void process(IContext context) {
        System.out.println("Hello, I am Asteroids EntityProcessor");
    }
}
