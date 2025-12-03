package model.service;

import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;
import model.entity.tower.Tower;

import java.util.List;

public class AttackService {

    private final TargetingService targetingService;
    private final List<Projectile> projectilesDestination;

    public AttackService(List<Projectile> projectilesDestination) {
        this.targetingService = new TargetingService();
        this.projectilesDestination = projectilesDestination;
    }

    /**
     * Méthode utilitaire pour que les tours trouvent leur cible idéale.
     * Délègue au TargetingService.
     */
    public Enemy findBestTarget(Tower tower, List<Enemy> enemies) {
        return targetingService.findClosestEnemyInRange(
                tower.getPosition(),
                tower.getRange(),
                enemies);
    }

    /**
     * Appelé par la Tour quand elle a créé son projectile.
     * Le service l'ajoute à la liste pour qu'il soit rendu et mis à jour par le
     * jeu.
     */
    public void spawnProjectile(Projectile p) {
        if (p != null) {
            projectilesDestination.add(p);
        }
    }
}