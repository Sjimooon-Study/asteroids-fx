package asteroidsfx.app;

import java.util.List;
import java.util.ServiceLoader;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import asteroidsfx.common.services.IEntityProcessingService;
import asteroidsfx.common.services.IGamePluginService;
import asteroidsfx.common.services.IPostEntityProcessingService;

@Configuration
public class ModuleConfig {
    public ModuleConfig() {
    }

    @Bean
    public Game game() {
        return new Game(getGamePluginServices(), getEntityProcessingServices(), getPostEntityProcessingServices());
    }

    @Bean
    public List<IGamePluginService> getGamePluginServices() {
        return ServiceLoader.load(IGamePluginService.class).stream().map(ServiceLoader.Provider::get).toList();
    }

    @Bean
    public List<IEntityProcessingService> getEntityProcessingServices() {
        return ServiceLoader.load(IEntityProcessingService.class).stream().map(ServiceLoader.Provider::get).toList();
    }

    @Bean
    public List<IPostEntityProcessingService> getPostEntityProcessingServices() {
        return ServiceLoader.load(IPostEntityProcessingService.class).stream().map(ServiceLoader.Provider::get).toList();
    }
}
