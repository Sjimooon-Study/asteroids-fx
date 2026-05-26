package asteroidsfx.common.data;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface IWorld {
    UUID addEntity(IEntity entity);
    Collection<IEntity> getEntities();
    void removeEntity(UUID id);
    void removeEntity(IEntity entity);
    <E extends IEntity> List<IEntity> getEntities(Class<E> entityType);
}
