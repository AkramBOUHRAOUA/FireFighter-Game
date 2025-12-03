package model.entity.tower;

import java.util.List;

import model.service.AttackService;
import util.Position;
import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;

public interface Tower {

    String getName();

    Position getPosition();
    void setPosition(Position position);

    double getRange();

    double getDamage();

    double getAttackSpeed();

    int getCost();

    boolean canTarget(Enemy enemy);

    Projectile createProjectile(Enemy target);

    void update(double deltaTime, List<Enemy> enemies, AttackService attackService);
}
