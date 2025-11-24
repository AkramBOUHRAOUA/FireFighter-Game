package model.services;

import model.Visitor.FireFinder;
import model.elements.BoardElement;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FireExtinguishService {

    private final FireFinder fireFinder = new FireFinder();
    private final MovementService movement;

    public FireExtinguishService(MovementService movement) {
        this.movement = movement;
    }

    public void moveOneAndExtinguish(World world,
            Position newPos,
            BoardElement firefighter,
            HashMap<Position, ArrayList<BoardElement>> current,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        movement.addElement(newMap, newPos, firefighter);
        ext.add(newPos);

        List<Position> fires = firePositions(current);

        ext.addAll(world.neighbors(newPos).stream()
                .filter(fires::contains)
                .toList());
    }

    public void moveTwoAndExtinguish(World world,
            List<Position> positions,
            BoardElement firefighter,
            HashMap<Position, ArrayList<BoardElement>> current,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        // La case finale est positions.get(1)
        movement.addElement(newMap, positions.get(1), firefighter);

        ext.addAll(positions);

        List<Position> fires = firePositions(current);

        for (Position p : positions) {
            ext.addAll(world.neighbors(p).stream()
                    .filter(fires::contains)
                    .toList());
        }
    }

    private List<Position> firePositions(HashMap<Position, ArrayList<BoardElement>> map) {
        List<Position> list = new ArrayList<>();
        for (Map.Entry<Position, ArrayList<BoardElement>> entry : map.entrySet()) {
            for (BoardElement el : entry.getValue()) {
                if (el.accept(fireFinder)) {
                    list.add(entry.getKey());
                    break;
                }
            }
        }
        return list;
    }
}
