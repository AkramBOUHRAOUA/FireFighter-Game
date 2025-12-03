package model.service;

import model.entity.enemy.Enemy;
import model.factory.EnemyFactory;
import model.wave.WaveConfig;
import java.util.List;

public class WaveService {

    private final List<WaveConfig> waveConfigs;

    public WaveService(List<WaveConfig> waveConfigs) {
        this.waveConfigs = waveConfigs;
    }


    public Enemy createEnemyInstance(Class<? extends Enemy> clazz) {
        return EnemyFactory.createEnemy(clazz);
    }
}