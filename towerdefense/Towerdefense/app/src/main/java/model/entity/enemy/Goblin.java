package model.entity.enemy;

import model.world.GameMap;

public class Goblin extends BaseEnemy {

    public Goblin() {
        super(0.8, 30, 15, false, 10);
    }

    @Override
    public void update(double deltaTime, GameMap map) {
        map.getMovementService().moveEnemyAlongPath(this, deltaTime, map);
    }
}