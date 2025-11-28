package model.elements.ExtinguishFire;

import javafx.scene.image.Image;
import model.Visitor.CrossableByFirefighter;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.elements.DynamicElement;
import model.world.World;
import util.Position;

import java.util.*;

public abstract class FireFighters implements DynamicElement {

    public abstract Image getImage();

    @Override
    public abstract Boolean accept(Visitor visitor);

    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> map) {

        // Trouve une position valide pour le pompier
        Position pos = world.randomPosition();
        while (!canInitialise(pos, map)) {
            pos = world.randomPosition();
        }
        addElement(map, pos);
    }

    protected void addElement(HashMap<Position, ArrayList<BoardElement>> map,
            Position pos) {
        map.computeIfAbsent(pos, k -> new ArrayList<>()).add(this);
    }

    // Le pompier peut initialement être placé uniquement dans des cases
    // traversables
    protected boolean canInitialise(Position pos,
            HashMap<Position, ArrayList<BoardElement>> map) {

        if (!map.containsKey(pos))
            return true;

        for (BoardElement el : map.get(pos)) {
            if (!el.accept(new CrossableByFirefighter()))
                return false;
        }
        return true;
    }

    // Vérifie si le pompier peut se déplacer dans une case
    protected boolean canMove(Position pos,
            HashMap<Position, ArrayList<BoardElement>> currentMap,
            HashMap<Position, ArrayList<BoardElement>> newMap) {
        // Vérifier l'état actuel
        if (!currentMap.containsKey(pos) && !newMap.containsKey(pos))
            return true;

        // Fusionner temporairement les deux (virtuellement)
        ArrayList<BoardElement> combined = new ArrayList<>();

        if (currentMap.containsKey(pos))
            combined.addAll(currentMap.get(pos));
        if (newMap.containsKey(pos))
            combined.addAll(newMap.get(pos));

        for (BoardElement el : combined) {
            if (!el.accept(new CrossableByFirefighter()))
                return false;
        }

        return true;
    }

    @Override
    public abstract void update(World world,
            Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition);

    @Override
    public int getLayer() {
        return 2;
    }

}
