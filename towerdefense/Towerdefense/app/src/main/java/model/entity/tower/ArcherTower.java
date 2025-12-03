package model.entity.tower;

import model.entity.enemy.Enemy;
import model.entity.projectile.Arrow;
import model.entity.projectile.Projectile;
import util.Position;

public class ArcherTower extends BaseTower {

    public ArcherTower(Position position) {
        super(position, 5.0, 5.0, 0.8, 60);
    }

    @Override
    public String getName() {
        return "Archer Tower";
    }

    @Override
    public Projectile createProjectile(Enemy target) {
        return new Arrow(this.damage, 10.0, this.position, target);
    }

    // ... reste inchangé (canTarget)
    @Override
    public boolean canTarget(Enemy enemy) {
        if (enemy.isDead())
            return false;
        return position.distanceTo(enemy.getPosition()) <= range * range;
    }
}