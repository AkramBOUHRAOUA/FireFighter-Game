package model.entity.enemy;

import model.world.GameMap;

public class Dragon extends BaseEnemy {

    public Dragon() {
        super(1.2, 200, 100, true, 30);
    }

    @Override
    public void update(double deltaTime, GameMap map) {
        map.getMovementService().moveEnemyAlongPath(this, deltaTime, map);
    }
}
