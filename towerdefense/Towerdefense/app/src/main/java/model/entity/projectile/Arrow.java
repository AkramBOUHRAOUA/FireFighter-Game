package model.entity.projectile;

import model.entity.enemy.Enemy;
import util.Position;

public class Arrow extends Projectile {

    public Arrow(double damage, double speed, Position position, Enemy target) {
        super(damage, speed, position, target);
    }
}
