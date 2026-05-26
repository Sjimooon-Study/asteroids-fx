package asteroidsfx.common.services;

import asteroidsfx.common.data.IContext;

public interface IGameModuleService {
    void start(IContext context);
    void stop(IContext context);
}
