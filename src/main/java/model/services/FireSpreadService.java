package model.services;

import model.Visitor.CrossableByFire;
import model.Visitor.RockeryFinder;
import model.elements.BoardElement;
import model.elements.Flammable.Fire;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

public class FireSpreadService {

    private final MovementService movement;
    private final CrossableByFire crossable = new CrossableByFire();
    private final RockeryFinder rockeryFinder = new RockeryFinder();

    public FireSpreadService(MovementService movement) {
        this.movement = movement;
    }

    public void keepCurrentFire(World world,
            Position pos,
            Fire fire,
            HashMap<Position, ArrayList<BoardElement>> newMap) {

        if (movement.canEnter(newMap, pos, crossable)) {
            movement.addElement(newMap, pos, fire);
        }
    }

    public void spreadIfNeeded(World world,
            Position pos,
            Fire fire,
            int turns,
            HashMap<Position, ArrayList<BoardElement>> current,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> extinguishPositions) {

        boolean inRockery = isInRockery(pos, current);

        boolean mustSpread = (!inRockery && world.stepNumber() % 2 == 0)
                || (inRockery && turns == 4);

        if (!mustSpread)
            return;

        for (Position neigh : world.neighbors(pos)) {
            if (extinguishPositions.contains(neigh))
                continue;

            if (movement.canEnter(newMap, neigh, crossable)) {
                movement.addElement(newMap, neigh, fire);
            }
        }
    }

    private boolean isInRockery(Position pos,
            HashMap<Position, ArrayList<BoardElement>> map) {
        if (!map.containsKey(pos))
            return false;
        for (BoardElement el : map.get(pos)) {
            if (el.accept(rockeryFinder)) {
                return true;
            }
        }
        return false;
    }
}
