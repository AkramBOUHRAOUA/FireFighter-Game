package model.entity.enemy;

import model.world.GameMap;
import util.Position;

public abstract class BaseEnemy implements Enemy {

    protected Position position;
    protected double health;
    protected double speed;
    protected int rewardCoins;
    protected int currentWaypointIndex;
    protected boolean flying;
    protected boolean reachedGoal;
    protected int damageToHouse;

    // NOUVEAU : Direction actuelle (pour l'animation)
    // Valeurs possibles : "right", "down", "up", "left"
    protected String direction = "right";

    public BaseEnemy(double speed, double health, int rewardCoins, boolean flying, int damageToHouse) {
        this.health = health;
        this.speed = speed;
        this.rewardCoins = rewardCoins;
        this.position = new Position(0, 0);
        this.currentWaypointIndex = 0;
        this.flying = flying;
        this.damageToHouse = damageToHouse;
        this.reachedGoal = false;
    }

    // Getter et Setter pour la direction
    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public double getHealth() {
        return health;
    }

    @Override
    public double getSpeed() {
        return speed;
    }

    @Override
    public int getRewardCoins() {
        return rewardCoins;
    }

    @Override
    public boolean isFlying() {
        return flying;
    }

    @Override
    public boolean isDead() {
        return health <= 0;
    }

    @Override
    public void takeDamage(double damage) {
        this.health -= damage;
    }

    @Override
    public boolean reachedGoal() {
        return reachedGoal;
    }

    public void markReachedGoal() {
        this.reachedGoal = true;
    }

    public int getCurrentWaypointIndex() {
        return currentWaypointIndex;
    }

    public void setCurrentWaypointIndex(int currentWaypointIndex) {
        this.currentWaypointIndex = currentWaypointIndex;
    }

    @Override
    public int getDamageToHouse() {
        return damageToHouse;
    }

    @Override
    public abstract void update(double deltaTime, GameMap map);
}