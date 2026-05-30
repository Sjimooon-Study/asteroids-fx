package asteroidsfx.common.data;

public interface IWeapon {
    void setEmittingMateriel(IMateriel entity);
    void fire(IContext context);
    void cool();
}
