package model.entity.enemy;

import model.world.GameMap;
import util.Position;

public interface Enemy {

    Position getPosition();

    void setPosition(Position position);

    double getHealth();

    void takeDamage(double amount);

    boolean isDead();

    double getSpeed();

    int getRewardCoins();

    boolean isFlying();

    boolean reachedGoal();

    int getDamageToHouse();

    void update(double deltaTime, GameMap map);
}
