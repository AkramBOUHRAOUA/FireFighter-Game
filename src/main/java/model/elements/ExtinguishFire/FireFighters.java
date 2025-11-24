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
    public void initialize(World world,HashMap<Position, ArrayList<BoardElement>> map) {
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

    protected boolean canInitialise(Position pos, HashMap<Position, ArrayList<BoardElement>> map) {
        if (!map.containsKey(pos))
            return true;
        for (BoardElement el : map.get(pos)) {
            if (!el.accept(new CrossableByFirefighter()))
                return false;
        }
        return true;
    }

    protected boolean canMove(Position pos, HashMap<Position, ArrayList<BoardElement>> map) {
        if (!map.containsKey(pos))
            return true;
        for (BoardElement el : map.get(pos)) {
            if (!el.accept(new CrossableByFirefighter()))
                return false;
        }
        return true;
    }

    @Override
    public abstract void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition);
}
