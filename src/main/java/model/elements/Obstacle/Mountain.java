package model.elements.Obstacle;

import javafx.scene.image.Image;
import model.Visitor.*;
import model.elements.BoardElement;
import model.services.MovementService;
import model.world.World;
import util.Position;

import java.util.*;

public class Mountain extends Obstacles {

    private static final Image IMAGE = new Image("/view/images/mountain.png");
    private final MovementService movement = new MovementService();

    public Mountain() {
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
    public void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        ArrayList<Position> existingMountains = getMountainsPositions(elementPosition);

        // First mountain: place anywhere valid
        if (existingMountains.isEmpty()) {
            Position pos = world.randomPosition();
            while (!canInitialise(pos, elementPosition)) {
                pos = world.randomPosition();
            }
            addElement(elementPosition, pos);
            return;
        }

        // Next mountains attach next to existing ones
        Random random = new Random();
        while (true) {
            Position base = existingMountains.get(random.nextInt(existingMountains.size()));
            for (Position neigh : world.neighbors(base)) {
                if (canInitialise(neigh, elementPosition)) {
                    addElement(elementPosition, neigh);
                    return;
                }
            }
        }
    }

    private ArrayList<Position> getMountainsPositions(HashMap<Position, ArrayList<BoardElement>> map) {
        ArrayList<Position> list = new ArrayList<>();

        for (var entry : map.entrySet()) {
            for (BoardElement el : entry.getValue()) {
                if (el.accept(new MountainFinder())) {
                    list.add(entry.getKey());
                }
            }
        }
        return list;
    }

    private boolean canInitialise(Position pos, HashMap<Position, ArrayList<BoardElement>> map) {
        return movement.canEnter(map, pos, new CrossableByMountain());
    }

    private void addElement(HashMap<Position, ArrayList<BoardElement>> map, Position pos) {
        movement.addElement(map, pos, this);
    }

    @Override
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {
        newMap.computeIfAbsent(pos, k -> new ArrayList<>()).add(this);
    }
}
