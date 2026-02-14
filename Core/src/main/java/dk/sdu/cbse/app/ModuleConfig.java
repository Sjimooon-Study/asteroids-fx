package dk.sdu.cbse.app;

import org.springframework.context.annotation.Bean;

public class ModuleConfig {
    public ModuleConfig() {
    }

    @Bean
    public Game game() {
        return new Game();
    }
}
