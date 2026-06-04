package asteroidsfx.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.lang.module.ModuleReference;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class ModuleLayerConfiguration {
    @Bean
    public ModuleLayer pluginModuleLayer() {
        /*
          Move modules with split packages to a directory named "plugins" in the root (next to the "mods-mvn" directory).
          Move the Asteroids module - it has been prepared to be used with the ServiceLoader.
          The other modules does all have parameterless constructors and set provides ... with ... in module-info.java.
         */
        return createModuleLayer(Paths.get("plugins"));
    }

    @Bean
    public ModuleLayerServiceRegistrar moduleLayerServiceRegistrar(ModuleLayer moduleLayer) {
        return new ModuleLayerServiceRegistrar(moduleLayer);
    }

    /**
     * Create module layer that discover modules from the filesystem.
     * @param path Directory with plugins JARs.
     * @return New module layer for path.
     */
    private ModuleLayer createModuleLayer(Path path) {
        // Search for plugins in the plugins directory.
        ModuleFinder pluginsFinder = ModuleFinder.of(path);

        // Find all names of all found plugin modules.
        List<String> plugins = pluginsFinder
                .findAll()
                .stream()
                .map(ModuleReference::descriptor)
                .map(ModuleDescriptor::name)
                .collect(Collectors.toList());

        // Create configuration that will resolve plugin modules.
        // (verify that the graph of modules is correct).
        java.lang.module.Configuration pluginsConfiguration = ModuleLayer
                .boot()
                .configuration()
                .resolve(pluginsFinder, ModuleFinder.of(), plugins);

        // Create a module layer for plugins.
        return ModuleLayer.boot().defineModulesWithOneLoader(pluginsConfiguration, ClassLoader.getSystemClassLoader());
    }
}
