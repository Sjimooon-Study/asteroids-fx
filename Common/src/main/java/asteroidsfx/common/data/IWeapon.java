package asteroidsfx.common.data;

public interface IWeapon {
    void setEmittingEntity(IEntity entity);
    void fire(IContext context);
    void cool();
}
