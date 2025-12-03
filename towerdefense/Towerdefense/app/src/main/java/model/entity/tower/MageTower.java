package model.entity.tower;

import model.entity.enemy.Enemy;
import model.entity.projectile.Fireball;
import model.entity.projectile.Projectile;
import util.Position;

public class MageTower extends BaseTower {

    public MageTower(Position position) {
        super(position, 4.0, 15.0, 0.5, 120);
    }

    @Override
    public String getName() {
        return "Mage Tower";
    }

    @Override
    public Projectile createProjectile(Enemy target) {
        return new Fireball(this.damage, 8.0, this.position, target);
    }

    @Override
    public boolean canTarget(Enemy enemy) {
        if (enemy.isDead())
            return false;
        return position.distanceTo(enemy.getPosition()) <= range * range;
    }
}