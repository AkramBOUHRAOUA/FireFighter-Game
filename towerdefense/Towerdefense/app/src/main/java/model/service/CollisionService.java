package model.service;

import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;
import model.world.GameMap;
import model.world.House;

import java.util.Iterator;
import java.util.List;

public class CollisionService {

    // Rayon de collision : 0.5 case (suffisant pour toucher graphiquement)
    private static final double HIT_RADIUS_SQ = 0.5 * 0.5;

    public void handleProjectilesCollisions(List<Projectile> projectiles,
            List<Enemy> enemies,
            EconomyService economy,
            GameMap map) {

        Iterator<Projectile> itP = projectiles.iterator();
        while (itP.hasNext()) {
            Projectile p = itP.next();
            boolean hitSomething = false;

            // 1. Cas : Projectile guidé (déjà marqué comme touché par MovementService)
            if (p.hasHit()) {
                applyDamage(p, p.getTarget(), economy);
                itP.remove();
                continue;
            }

            // 2. Cas : Collision physique (vérification distance)
            for (Enemy e : enemies) {
                if (e.isDead())
                    continue;

                // On vérifie si le projectile est entré dans la hitbox de l'ennemi
                if (p.getPosition().distanceTo(e.getPosition()) < HIT_RADIUS_SQ) {
                    applyDamage(p, e, economy);
                    p.markHit();
                    hitSomething = true;
                    break; // Un projectile touche un seul ennemi (sauf AOE)
                }
            }

            if (hitSomething) {
                itP.remove();
            }
        }
    }

    private void applyDamage(Projectile p, Enemy e, EconomyService economy) {
        if (e == null || e.isDead())
            return;

        e.takeDamage(p.getDamage());

        // C'est ICI qu'on gagne l'argent
        if (e.isDead()) {
            economy.rewardEnemyKill(e.getRewardCoins());
        }
    }

    public void handleEnemiesReachingHouse(List<Enemy> enemies, House house) {
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy e = it.next();
            // Si l'ennemi est très proche de la maison (< 0.2 case)
            if (e.reachedGoal() || e.getPosition().distanceTo(house.getPosition()) < 0.2) {
                house.takeDamage(e.getDamageToHouse());
                it.remove();
            }
        }
    }

    public void updateProjectile(Projectile projectile, double deltaTime) {
    }
}