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

    // Service pour vérifier si la case est traversable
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

    // Placement initial d'un rocher dans une case compatible
    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        Position position = world.randomPosition();

        while (!canInitialise(position, elementPosition)) {
            position = world.randomPosition();
        }

        addElement(elementPosition, position);
    }

    // Vérifie si un rocher peut occuper cette case
    private boolean canInitialise(Position pos,
            HashMap<Position, ArrayList<BoardElement>> map) {
        return movement.canEnter(map, pos, new CrossableByRockery());
    }

    // Ajoute un rocher dans la case
    private void addElement(HashMap<Position, ArrayList<BoardElement>> map,
            Position pos) {
        movement.addElement(map, pos, this);
    }

    // Les rochers sont statiques, comme les montagnes
    @Override
    public void update(World world,
            Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {

        newElementPosition
                .computeIfAbsent(position, k -> new ArrayList<>())
                .add(this);
    }
}
