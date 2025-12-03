package model.entity.enemy;

import model.world.GameMap;

public class Orc extends BaseEnemy {

    public Orc() {
        super(0.7, 100, 25, false, 20);
    }

    @Override
    public void update(double deltaTime, GameMap map) {
        map.getMovementService().moveEnemyAlongPath(this, deltaTime, map);
    }
}
