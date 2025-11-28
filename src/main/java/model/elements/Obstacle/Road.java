package model.elements.Obstacle;

import javafx.scene.image.Image;
import model.Visitor.*;
import model.elements.BoardElement;
import model.world.World;
import util.Position;
import model.services.MovementService;

import java.util.*;

public class Road extends Obstacles {

    private static final Image IMAGE = new Image("/view/images/road.png");
    private final MovementService movement = new MovementService();

    public Road() {
    }

    @Override
    public Image getImage() {
        return IMAGE;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        return visitor.visit(this);
    }

    // Génère un réseau routier en s'étendant depuis les routes existantes
    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        ArrayList<Position> roadPositions = getRoadPositions(elementPosition);

        // Première route : placement simple
        if (roadPositions.isEmpty()) {
            Position position = world.randomPosition();
            while (!canInitialise(position, elementPosition)) {
                position = world.randomPosition();
            }
            addElement(elementPosition, position);
            return;
        }

        // Routes suivantes : expansion autour d'une route existante
        Random random = new Random();
        while (true) {
            Position pos = roadPositions.get(random.nextInt(roadPositions.size()));

            for (Position neigh : world.neighbors(pos)) {
                if (canInitialise(neigh, elementPosition)
                        && squareProblem(neigh, elementPosition)) {

                    addElement(elementPosition, neigh);
                    return;
                }
            }
        }
    }

    // Recherche toutes les cases contenant une route
    private ArrayList<Position> getRoadPositions(HashMap<Position, ArrayList<BoardElement>> elementPosition) {
        ArrayList<Position> roads = new ArrayList<>();

        for (var entry : elementPosition.entrySet()) {
            for (BoardElement el : entry.getValue()) {
                if (el.accept(new RoadFinder())) {
                    roads.add(entry.getKey());
                }
            }
        }
        return roads;
    }

    // Empêche la formation de carrés 2x2
    private boolean squareProblem(Position pos,
            HashMap<Position, ArrayList<BoardElement>> map) {

        return !formsSquare(pos, new Position(pos.row() - 1, pos.column()),
                new Position(pos.row() - 1, pos.column() - 1),
                new Position(pos.row(), pos.column() - 1), map)
                &&
                !formsSquare(pos, new Position(pos.row() - 1, pos.column()),
                        new Position(pos.row() - 1, pos.column() + 1),
                        new Position(pos.row(), pos.column() + 1), map)
                &&
                !formsSquare(pos, new Position(pos.row(), pos.column() - 1),
                        new Position(pos.row() + 1, pos.column() - 1),
                        new Position(pos.row() + 1, pos.column()), map)
                &&
                !formsSquare(pos, new Position(pos.row() + 1, pos.column()),
                        new Position(pos.row() + 1, pos.column() + 1),
                        new Position(pos.row(), pos.column() + 1), map);
    }

    // Vérifie si trois routes entourent la nouvelle → forme un carré
    private boolean formsSquare(Position p1, Position p2, Position p3, Position p4,
            HashMap<Position, ArrayList<BoardElement>> map) {

        ArrayList<BoardElement> list = getElementsAtPositions(List.of(p1, p2, p3, p4), map);

        long count = list.stream().filter(el -> el.accept(new RoadFinder())).count();
        return count == 3;
    }

    // Récupère tous les éléments présents dans 4 cases
    private ArrayList<BoardElement> getElementsAtPositions(List<Position> posList,
            HashMap<Position, ArrayList<BoardElement>> map) {

        ArrayList<BoardElement> res = new ArrayList<>();

        for (Position pos : posList) {
            if (map.containsKey(pos))
                res.addAll(map.get(pos));
        }
        return res;
    }

    private boolean canInitialise(Position pos, HashMap<Position, ArrayList<BoardElement>> map) {
        return movement.canEnter(map, pos, new CrossableByRoad());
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
