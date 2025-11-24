package model.elements;

import java.util.ArrayList;
import java.util.HashMap;

import model.world.World;
import util.Position;

public interface DynamicElement extends BoardElement {
    @Override
    void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition);

    @Override
    void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition);
}
