package model.entity.tower;

import model.entity.enemy.Enemy;
import util.Position;

public class BarbarianUnit {
    private Position position;
    private final Position spawnPos; // Le point d'origine ("La Caserne")
    private double health;
    private double damage;
    private double speed = 2.0;

    private Enemy target;
    private double attackCooldown = 0;

    // Rayon max autour de la tour (ex: 3 cases)
    private final double LEASH_RANGE = 3.0;

    public BarbarianUnit(Position spawnPos) {
        this.spawnPos = spawnPos;
        this.position = spawnPos;
        this.health = 30;
        this.damage = 4;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public void update(double dt, java.util.List<Enemy> enemies) {
        if (attackCooldown > 0)
            attackCooldown -= dt;

        // 1. Vérification : Si la cible est trop loin de la MAISON (spawnPos), on
        // l'abandonne
        if (target != null) {
            double distFromHome = spawnPos.distanceTo(target.getPosition());
            if (distFromHome > LEASH_RANGE * LEASH_RANGE) { // * au carré pour optimiser ou pas
                target = null; // On lâche l'affaire
            }
        }

        // 2. Recherche de cible (seulement celles proches de la maison)
        if (target == null || target.isDead()) {
            target = findEnemyNearHome(enemies);
        }

        // 3. Mouvement
        if (target != null) {
            // Combat ou Poursuite
            double distSq = position.distanceTo(target.getPosition());
            if (distSq < 0.25) {
                if (attackCooldown <= 0) {
                    target.takeDamage(damage);
                    this.health -= 2;
                    attackCooldown = 1.0;
                }
            } else {
                moveTo(target.getPosition(), dt);
            }
        } else {
            // Pas d'ennemi ? Retour à la maison (SpawnPos)
            if (position.distanceTo(spawnPos) > 0.1) {
                moveTo(spawnPos, dt);
            }
        }
    }

    private void moveTo(Position targetPos, double dt) {
        double dx = targetPos.x() - position.x();
        double dy = targetPos.y() - position.y();
        double dist = Math.sqrt(dx * dx + dy * dy);

        if (dist > 0.01) {
            double move = speed * dt;
            // On évite le dépassement
            if (move >= dist) {
                this.position = targetPos;
            } else {
                this.position = new Position(position.x() + (dx / dist) * move, position.y() + (dy / dist) * move);
            }
        }
    }

    // Nouvelle méthode de ciblage "Défensive"
    private Enemy findEnemyNearHome(java.util.List<Enemy> enemies) {
        Enemy closest = null;
        double minDst = LEASH_RANGE * LEASH_RANGE; // On ne cherche que dans la zone de garde

        for (Enemy e : enemies) {
            // On vérifie la distance par rapport au POSTE DE GARDE, pas au barbare actuel
            double d = spawnPos.distanceTo(e.getPosition());
            if (d < minDst) {
                minDst = d;
                closest = e;
            }
        }
        return closest;
    }
}