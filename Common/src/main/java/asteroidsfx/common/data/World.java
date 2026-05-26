package asteroidsfx.common.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class World implements IWorld {
    private final Map<UUID, IEntity> entities = new ConcurrentHashMap<>();

    @Override
    public UUID addEntity(IEntity entity) {
        entities.put(entity.getId(), entity);

        return entity.getId();
    }

    @Override
    public void removeEntity(UUID entityId) {
        entities.remove(entityId);
    }

    @Override
    public void removeEntity(IEntity entity) {
        entities.remove(entity.getId());
    }

    @Override
    public Collection<IEntity> getEntities() {
        return entities.values();
    }

    @Override
    public <E extends IEntity> List<IEntity> getEntities(Class<E> entityType) {
        List<IEntity> r = new ArrayList<>();
        for (IEntity e : getEntities()) {
            if (entityType.equals(e.getClass())) {
                r.add(e);
            }
        }

        return r;
    }

    public IEntity getEntity(UUID Id) {
        return entities.get(Id);
    }
}
