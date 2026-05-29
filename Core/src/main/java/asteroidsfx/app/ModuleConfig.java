package asteroidsfx.app;

import java.util.List;
import java.util.ServiceLoader;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import asteroidsfx.common.services.IProcessingService;
import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.common.services.IPostProcessingService;

// Java-based container configuration.
//@Configuration
//@Import(Game.class)
//public class ModuleConfig {
//    @Bean
//    public List<IGameModuleService> getGamePluginServices() {
//        return ServiceLoader.load(IGameModuleService.class).stream().map(ServiceLoader.Provider::get).toList();
//    }
//
//    @Bean
//    public List<IProcessingService> getEntityProcessingServices() {
//        return ServiceLoader.load(IProcessingService.class).stream().map(ServiceLoader.Provider::get).toList();
//    }
//
//    @Bean
//    public List<IPostProcessingService> getPostEntityProcessingServices() {
//        return ServiceLoader.load(IPostProcessingService.class).stream().map(ServiceLoader.Provider::get).toList();
//    }
//}

// Plus, this should be written in the 'module-info.java' of the modules providing the services:
// provides IGameModuleService with PlayerModule;
// provides IProcessingService with PlayerControlSystem;
// ...

// An alternative is to do scanning Spring, where this file configuration file is not needed.
