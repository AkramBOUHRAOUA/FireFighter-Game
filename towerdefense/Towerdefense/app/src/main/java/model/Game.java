package model;

import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;
import model.entity.tower.Tower;
import model.service.*;
import model.wave.Wave;
import model.wave.WaveConfig;
import model.world.GameMap;
import model.world.House;
import util.Position;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private final GameState state;

    // Services (Idéalement injectés, mais on les garde ici pour simplifier la
    // transition)
    private final TowerPlacementService towerPlacementService;
    private final MovementService movementService;
    private final AttackService attackService;
    private final CollisionService collisionService;
    private final WaveService waveService;
    private final EconomyService economyService;

    private boolean isWaveActive = false;

    public Game(GameMap map, House house, List<WaveConfig> waves, int startingCoins) {
        this.state = new GameState(map, house, waves, startingCoins);

        // Initialisation des services (Composition)
        this.towerPlacementService = new TowerPlacementService();
        this.movementService = new MovementService();
        this.attackService = new AttackService(this.state.getProjectiles());
        this.collisionService = new CollisionService();
        this.waveService = new WaveService(waves);
        this.economyService = new EconomyService(state.getEconomy());
    }

    public GameState getState() {
        return state;
    }

    public void startNextWave() {
        if (state.getCurrentWave().isFinished() && state.areAllEnemiesDead()) {
            state.gotoNextWave();
        }
        isWaveActive = true;
    }

    /**
     * Boucle principale (Game Loop).
     * Orchestre les services. Chaque ligne délègue une responsabilité.
     */
    public void update(double deltaTime) {
        if (!isWaveActive && state.getEnemies().isEmpty())
            return;

        updateWave(deltaTime);
        updateEntities(deltaTime);
        handleCollisions();
        cleanUpDeadEntities();
    }

    private void updateWave(double dt) {
        Wave currentWave = state.getCurrentWave();
        if (!currentWave.isFinished()) {
            currentWave.update(dt, waveService, state);
        } else if (state.areAllEnemiesDead()) {
            isWaveActive = false;
        }
    }

    private void updateEntities(double dt) {
        // Mouvement Ennemis
        // Copie de liste pour éviter ConcurrentModificationException si modifiée
        // pendant l'itération
        for (Enemy e : new ArrayList<>(state.getEnemies())) {
            movementService.moveEnemyAlongPath(e, dt, state.getMap());
        }

        // Action Tours
        for (Tower t : state.getTowers()) {
            t.update(dt, state.getEnemies(), attackService);
        }

        // Mouvement Projectiles
        for (Projectile p : new ArrayList<>(state.getProjectiles())) {
            movementService.moveProjectile(p, dt);
        }
    }

    private void handleCollisions() {
        collisionService.handleProjectilesCollisions(state.getProjectiles(), state.getEnemies(), economyService,
                state.getMap());
        collisionService.handleEnemiesReachingHouse(state.getEnemies(), state.getHouse());
    }

    private void cleanUpDeadEntities() {
        state.getEnemies().removeIf(e -> e.isDead() || e.reachedGoal());
        // On pourrait aussi nettoyer les projectiles ici si besoin
    }

    public void sellTowerAt(Position pos) {
        // Logique de recherche déléguée au State ou à un Service serait mieux,
        // mais acceptable ici pour une Façade simple.
        Tower target = state.getTowers().stream()
                .filter(t -> t.getPosition().distanceTo(pos) < 0.8)
                .findFirst()
                .orElse(null);

        if (target != null) {
            state.getTowers().remove(target);
            // Formule magique du remboursement (pourrait être dans EconomyService)
            int refund = (int) (target.getCost() * 0.7);
            economyService.addCoins(refund);
        }
    }

    public void handleTowerPlacement(Class<? extends Tower> towerClass, Position position) {
        state.placeTower(towerClass, position, towerPlacementService, economyService);
    }
}