package model.Builder;

public interface IGameBuilder {

        IGameBuilder setFire(int fire);
        IGameBuilder setFireFighter(int fireFighter);
        IGameBuilder setCloud(int cloud);
        IGameBuilder setMotorizedFireFighter(int motorizedFireFighter);
        IGameBuilder setMountain(int mountain);
        IGameBuilder setRoad(int road);
        IGameBuilder setRockery(int rockery);
        void build();

}
