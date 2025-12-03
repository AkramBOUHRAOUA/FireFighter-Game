package model.entity.tower;

import java.util.List;

import model.entity.enemy.Enemy;
import model.service.AttackService;
import util.Position;
import model.entity.projectile.Projectile;

public abstract class BaseTower implements Tower {

    protected Position position;
    protected double range;
    protected double damage;
    protected double attackSpeed; // attacks per second
    protected double timeSinceLastShot;
    protected int cost;

    public BaseTower(Position position, double range, double damage, double attackSpeed, int cost) {
        this.position = position;
        this.range = range;
        this.damage = damage;
        this.attackSpeed = attackSpeed;
        this.cost = cost;
        this.timeSinceLastShot = 0;
    }

    // Getters
    @Override
    public Position getPosition() {
        return position;
    }

    // dans BaseTower.java
    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public double getRange() {
        return range;
    }

    @Override
    public double getDamage() {
        return damage;
    }

    @Override
    public double getAttackSpeed() {
        return attackSpeed;
    }

    @Override
    public int getCost() {
        return cost;
    }

    @Override
    public void update(double deltaTime, List<Enemy> enemies, AttackService attackService) {
        timeSinceLastShot += deltaTime;

        double shotInterval = 1.0 / attackSpeed;
        if (timeSinceLastShot < shotInterval)
            return;

        Enemy target = attackService.findBestTarget(this, enemies);

        if (target != null) {
            Projectile p = createProjectile(target);
            attackService.spawnProjectile(p);
            timeSinceLastShot = 0;
        }
    }

    @Override
    public abstract String getName();
}
