package model.elements.Obstacle;

import javafx.scene.image.Image;
import model.Visitor.CrossableByRockery;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.world.World;
import util.Position;
import model.services.MovementService;

import java.util.ArrayList;
import java.util.HashMap;

public class Rockery implements BoardElement {

    private static final Image IMAGE = new Image("/view/images/rockery.png");
    private final MovementService movement = new MovementService();

    @Override
    public Image getImage() {
        return IMAGE;
    }

    public Rockery() {
    }

    @Override
    public Boolean accept(Visitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        Position position = world.randomPosition();

        while (!canInitialise(position, elementPosition)) {
            position = world.randomPosition();
        }

        addElement(elementPosition, position);
    }

    private boolean canInitialise(Position pos, HashMap<Position, ArrayList<BoardElement>> map) {
        return movement.canEnter(map, pos, new CrossableByRockery());
    }

    private void addElement(HashMap<Position, ArrayList<BoardElement>> map, Position pos) {
        movement.addElement(map, pos, this);
    }

    @Override
    public void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {

        newElementPosition
                .computeIfAbsent(position, k -> new ArrayList<>())
                .add(this);
    }
}
