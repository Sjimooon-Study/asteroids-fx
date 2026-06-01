package asteroidsfx.saucers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class SaucerFactory implements ApplicationContextAware {
    private ApplicationContext applicationContext;

    public SaucerEntity createSaucer() {
        return applicationContext.getBean(SaucerEntity.class);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }
}
