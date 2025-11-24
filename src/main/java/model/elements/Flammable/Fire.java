package model.elements.Flammable;

import javafx.scene.image.Image;
import model.Visitor.*;
import model.elements.BoardElement;
import model.elements.DynamicElement;
import model.services.FireSpreadService;
import model.services.MovementService;
import model.world.World;
import util.Position;

import java.util.*;

public class Fire implements DynamicElement {

    private int turns = 0;
    private static final Image IMAGE = new Image("/view/images/fire.png");

    private final MovementService movementService;
    private final FireSpreadService spreadService;

    public Fire(MovementService movementService, FireSpreadService spreadService) {
        this.movementService = movementService;
        this.spreadService = spreadService;
    }

    public Fire() {
        this(new MovementService(), new FireSpreadService(new MovementService()));
        // tu pourras remplacer ce constructeur par de l’injection via GameBuilder
    }

    @Override
    public Image getImage() {
        return IMAGE;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        Position pos = world.randomPosition();
        while (!movementService.canEnter(elementPosition, pos, new CrossableByFire())) {
            pos = world.randomPosition();
        }
        movementService.addElement(elementPosition, pos, this);
        turns++;

    }

    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> extinguishPositions) {

        turns++;

        if (extinguishPositions.contains(pos))
            return;

        // garder le feu en place
        spreadService.keepCurrentFire(world, pos, this, newMap);

        // récupérer l’état courant
        HashMap<Position, ArrayList<BoardElement>> current = world.getElementPosition();

        // propagation
        spreadService.spreadIfNeeded(world, pos, this, turns, current, newMap, extinguishPositions);
    }
}
