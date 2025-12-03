package model.service;

import java.util.List;

import model.entity.enemy.BaseEnemy;
import model.entity.enemy.Enemy;
import util.Position;

public class TargetingService {

    public Enemy findClosestEnemyInRange(Position towerPos, double range, List<Enemy> enemies) {
        Enemy closest = null;
        double bestDistSq = range * range;

        for (Enemy e : enemies) {
            double d = towerPos.distanceTo(e.getPosition());
            if (d <= bestDistSq) {
                bestDistSq = d;
                closest = e;
            }
        }
        return closest;
    }

    public Enemy findFirstEnemyInPath(List<Enemy> enemies) {
        Enemy first = null;

        for (Enemy e : enemies) {
            BaseEnemy be = (BaseEnemy) e;
            if (first == null
                    || be.getCurrentWaypointIndex() > ((BaseEnemy) first).getCurrentWaypointIndex()) {
                first = e;
            }
        }
        return first;
    }

    public Enemy findStrongestInRange(Position towerPos, double range, List<Enemy> enemies) {
        Enemy strongest = null;
        double maxHP = -1;

        for (Enemy e : enemies) {
            double d = towerPos.distanceTo(e.getPosition());
            if (d <= range * range && e.getHealth() > maxHP) {
                maxHP = e.getHealth();
                strongest = e;
            }
        }
        return strongest;
    }
}
