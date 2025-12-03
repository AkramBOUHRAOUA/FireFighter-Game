package model.wave;

import model.GameState;
import model.entity.enemy.Enemy;

public class Wave {

    private final WaveConfig config;
    private double timeSinceStart;
    private double timeSinceLastSpawn;
    private int numberSpawned;

    public Wave(WaveConfig config) {
        this.config = config;
        this.timeSinceStart = 0;
        // Timer déjà écoulé = Spawn immédiat
        this.timeSinceLastSpawn = config.getSpawnIntervalSeconds() + 1.0;
        this.numberSpawned = 0;
    }

    public boolean isFinished() {
        return numberSpawned >= config.getSpawns().size();
    }

    public void update(double deltaTime, model.service.WaveService waveService, GameState state) {
        timeSinceStart += deltaTime;
        timeSinceLastSpawn += deltaTime;

        if (isFinished())
            return;

        if (timeSinceLastSpawn >= config.getSpawnIntervalSeconds()) {
            timeSinceLastSpawn = 0;

            Class<? extends Enemy> enemyClass = config.getSpawns().get(numberSpawned);
            Enemy e = waveService.createEnemyInstance(enemyClass);

            if (e != null) {
                if (!state.getMap().getPath().getPoints().isEmpty()) {
                    e.setPosition(state.getMap().getPath().getPoints().get(0));
                }
                state.getEnemies().add(e);
            }
            numberSpawned++;
        }
    }
}