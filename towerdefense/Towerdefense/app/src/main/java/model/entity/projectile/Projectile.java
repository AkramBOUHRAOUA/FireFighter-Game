package model.entity.projectile;

import model.entity.enemy.Enemy;
import model.service.CollisionService;
import util.Position;

public abstract class Projectile {

    protected Position position;
    protected final Enemy target;
    protected final double speed;
    protected final double damage;
    protected boolean hit;

    public Projectile(double damage, double speed, Position position, Enemy target) {
        this.damage = damage;
        this.speed = speed;
        this.position = position;
        this.target = target;
        this.hit = false;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public double getDamage() {
        return damage;
    }

    public double getSpeed() {
        return speed;
    }

    public Enemy getTarget() {
        return target;
    }

    public boolean hasHit() {
        return hit;
    }

    public void markHit() {
        this.hit = true;
    }

    public void update(double deltaTime, CollisionService collisionService) {
        collisionService.updateProjectile(this, deltaTime);
    }
}
