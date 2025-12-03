package model;

import model.economy.Economy;
import model.entity.enemy.Enemy;
import model.entity.projectile.Projectile;
import model.entity.tower.Tower;
import model.service.EconomyService;
import model.service.TowerPlacementService;
import model.wave.Wave;
import model.wave.WaveConfig;
import model.world.GameMap;
import model.world.House;
import util.Position;

import java.util.ArrayList;
import java.util.List;

public class GameState {

    private final GameMap map;
    private final House house;

    private final List<Tower> towers = new ArrayList<>();
    private final List<Enemy> enemies = new ArrayList<>();
    private final List<Projectile> projectiles = new ArrayList<>();

    private final List<WaveConfig> waveConfigs;
    private int currentWaveIndex = 0;
    private Wave currentWave;

    private final Economy economy;

    private boolean waveActive = false;

    public GameState(GameMap map, House house, List<WaveConfig> waves, int startingCoins) {
        this.map = map;
        this.house = house;
        this.waveConfigs = waves;
        this.economy = new Economy(startingCoins);
        this.currentWave = new Wave(waves.get(0));
    }

    public boolean isWaveActive() {
        return waveActive;
    }

    public void setWaveActive(boolean waveActive) {
        this.waveActive = waveActive;
    }

    public GameMap getMap() {
        return map;
    }

    public House getHouse() {
        return house;
    }

    public List<Tower> getTowers() {
        return towers;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public Wave getCurrentWave() {
        return currentWave;
    }

    public int getCurrentWaveIndex() {
        return currentWaveIndex;
    }

    public Economy getEconomy() {
        return economy;
    }

    public boolean areAllEnemiesDead() {
        return enemies.stream().allMatch(Enemy::isDead);
    }

    public void gotoNextWave() {
        if (currentWaveIndex + 1 < waveConfigs.size()) {
            currentWaveIndex++;
            currentWave = new Wave(waveConfigs.get(currentWaveIndex));
        }
    }

    public void placeTower(Class<? extends Tower> towerClass, Position pos,
            TowerPlacementService placementService, EconomyService economyService) {

        if (!map.isBuildable(pos)) {
            System.out.println("Construction interdite ici !");
            return;
        }

        for (Tower t : towers) {
            if (t.getPosition().distanceTo(pos) < 0.5) {
                System.out.println("Il y a déjà une tour ici !");
                return;
            }
        }

        try {
            Tower tower = towerClass.getConstructor(Position.class).newInstance(pos);
            if (economyService.canBuyTower(tower.getCost())) {
                placementService.placeTower(tower, pos, this);
                economyService.buyTower(tower.getCost());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}