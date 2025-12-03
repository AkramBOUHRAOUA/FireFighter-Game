package model.wave;

import java.util.List;
import model.entity.enemy.Enemy;

public class WaveConfig {

    private final List<Class<? extends Enemy>> enemyTypes;
    private final double spawnIntervalSeconds;

    public WaveConfig(List<Class<? extends Enemy>> enemyTypes, double spawnIntervalSeconds) {
        this.enemyTypes = enemyTypes;
        this.spawnIntervalSeconds = spawnIntervalSeconds;
    }

    public List<Class<? extends Enemy>> getSpawns() {
        return enemyTypes;
    }

    public double getSpawnIntervalSeconds() {
        return spawnIntervalSeconds;
    }
}
