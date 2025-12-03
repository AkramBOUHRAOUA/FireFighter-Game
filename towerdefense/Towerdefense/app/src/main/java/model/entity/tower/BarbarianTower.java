package model.entity.tower;

import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;
import util.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class BarbarianTower extends BaseTower {
    private final List<BarbarianUnit> units = new ArrayList<>();
    private double respawnTimer = 0;

    public BarbarianTower(Position position) {
        // Coût baissé à 80 ! (était 200). Comme ça tu peux en poser 3 au début.
        super(position, 3.0, 0, 0, 80);
    }

    // ... Le reste de la classe (spawn, update units) reste identique à ce que je
    // t'ai donné avant
    @Override
    public String getName() {
        return "Barbarian Hut";
    }

    @Override
    public Projectile createProjectile(Enemy target) {
        return null;
    }

    @Override
    public boolean canTarget(Enemy enemy) {
        return false;
    }

    public List<BarbarianUnit> getUnits() {
        return units;
    }

    @Override
    public void update(double deltaTime, List<Enemy> enemies, model.service.AttackService service) {
        Iterator<BarbarianUnit> it = units.iterator();
        while (it.hasNext()) {
            BarbarianUnit unit = it.next();
            unit.update(deltaTime, enemies);
            if (unit.isDead())
                it.remove();
        }
        if (units.size() < 2) {
            respawnTimer += deltaTime;
            if (respawnTimer >= 5.0) { 
                spawnBarbarian();
                respawnTimer = 0;
            }
        }
    }

    private void spawnBarbarian() {
        double offsetX = (Math.random() - 0.5) * 0.5;
        double offsetY = (Math.random() - 0.5) * 0.5;
        units.add(new BarbarianUnit(new Position(position.x() + offsetX, position.y() + offsetY)));
    }
}