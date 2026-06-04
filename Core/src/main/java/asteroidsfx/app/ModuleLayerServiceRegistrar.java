package asteroidsfx.app;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.support.BeanDefinitionOverrideException;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;

import asteroidsfx.common.services.IGameModuleService;
import asteroidsfx.common.services.IPostProcessingService;
import asteroidsfx.common.services.IProcessingService;

public class ModuleLayerServiceRegistrar implements BeanDefinitionRegistryPostProcessor {
    private final ModuleLayer layer;
    private final List<Class<?>> beanClasses = new ArrayList<>() {
        {
            add(IGameModuleService.class);
            add(IProcessingService.class);
            add(IPostProcessingService.class);
        }
    };

    public ModuleLayerServiceRegistrar(ModuleLayer layer) {
        this.layer = layer;
    }

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) throws BeansException {
        for (Class<?> beanClass : beanClasses) {
            var counter = new AtomicInteger(0);
            loadServices(beanClass).stream().forEach(provider -> {
                var service = provider.get();
                var beanDefinition = new RootBeanDefinition(service.getClass());
                try {
                    registry.registerBeanDefinition(getBeanName(service.getClass()) + counter.incrementAndGet(), beanDefinition);
                } catch (BeanDefinitionOverrideException e) {
                    // Ignore.
                }
            });
        }
    }

    private <T> ServiceLoader<T> loadServices(Class<T> type) {
        return ServiceLoader.load(layer, type);
    }

    private String getBeanName(Class<?> bean) {
        char[] c = bean.getSimpleName().toCharArray();
        c[0] = Character.toLowerCase(c[0]);

        return new String(c);
    }
}
