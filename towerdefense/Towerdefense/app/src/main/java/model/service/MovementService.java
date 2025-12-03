package model.service;

import model.entity.enemy.BaseEnemy;
import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;
import model.world.GameMap;
import util.Position;
import java.util.List;

public class MovementService {

    public void moveEnemyAlongPath(Enemy enemy, double deltaTime, GameMap gameMap) {
        List<Position> pathPoints = gameMap.getPath().getPoints();
        if (pathPoints.isEmpty())
            return;

        BaseEnemy base = (BaseEnemy) enemy;
        int idx = base.getCurrentWaypointIndex();

        if (idx >= pathPoints.size() - 1) {
            base.markReachedGoal();
            return;
        }

        Position current = enemy.getPosition();
        Position target = pathPoints.get(idx + 1);

        double dx = target.x() - current.x();
        double dy = target.y() - current.y();
        double dist = Math.sqrt(dx * dx + dy * dy);

        // --- MISE À JOUR DIRECTION ---
        // On détermine la direction dominante
        if (Math.abs(dx) > Math.abs(dy)) {
            base.setDirection(dx > 0 ? "right" : "left");
        } else {
            base.setDirection(dy > 0 ? "down" : "up");
        }
        // -----------------------------

        if (dist < 0.1) {
            base.setCurrentWaypointIndex(idx + 1);
            return;
        }

        double dirX = dx / dist;
        double dirY = dy / dist;
        double travel = enemy.getSpeed() * deltaTime;

        if (travel >= dist) {
            enemy.setPosition(target);
            base.setCurrentWaypointIndex(idx + 1);
        } else {
            enemy.setPosition(new Position(current.x() + dirX * travel, current.y() + dirY * travel));
        }
    }

    public void moveProjectile(Projectile projectile, double deltaTime) {
        if (projectile.getTarget() == null || projectile.getTarget().isDead()) {
            projectile.markHit();
            return;
        }
        if (projectile.hasHit())
            return;

        Position current = projectile.getPosition();
        Position targetPos = projectile.getTarget().getPosition();

        double dx = targetPos.x() - current.x();
        double dy = targetPos.y() - current.y();
        double dist = Math.sqrt(dx * dx + dy * dy);

        if (dist < 0.2) {
            projectile.setPosition(targetPos);
            projectile.markHit();
            return;
        }

        double travel = projectile.getSpeed() * deltaTime;
        if (travel >= dist) {
            projectile.setPosition(targetPos);
            projectile.markHit();
        } else {
            projectile.setPosition(new Position(
                    current.x() + (dx / dist) * travel,
                    current.y() + (dy / dist) * travel));
        }
    }
}