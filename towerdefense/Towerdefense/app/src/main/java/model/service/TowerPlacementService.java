package model.service;

import java.util.List;

import model.GameState;
import model.entity.tower.Tower;
import model.world.GameMap;
import util.Position;

public class TowerPlacementService {

    public boolean canPlaceTower(Position pos, GameMap map, List<Tower> towers) {
        if (!map.isInside(pos)) {
            return false;
        }
        for (Tower tower : towers) {
            if (tower.getPosition().equals(pos)) {
                return false;
            }
        }
        return true;
    }

    public void placeTower(Tower tower, Position pos, GameState state) {
        GameMap map = state.getMap();
        List<Tower> towers = state.getTowers();

        if (canPlaceTower(pos, map, towers)) {
            tower.setPosition(pos);
            towers.add(tower);
        }
    }
}
