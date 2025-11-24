package model.elements.Obstacle;

import javafx.scene.image.Image;
import model.Visitor.*;
import model.elements.BoardElement;
import model.services.MovementService;
import model.world.World;
import util.Position;

import java.util.*;

public class Mountain extends Obstacles {

    // Image affichée
    private static final Image IMAGE = new Image("/view/images/mountain.png");

    // Service pour vérifier traversabilité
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

    // Positionnement initial d’une montagne
    @Override
    public void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        ArrayList<Position> existingMountains = getMountainsPositions(elementPosition);

        // Si c'est la première montagne : placement aléatoire
        if (existingMountains.isEmpty()) {
            Position pos = world.randomPosition();
            while (!canInitialise(pos, elementPosition)) {
                pos = world.randomPosition();
            }
            addElement(elementPosition, pos);
            return;
        }

        // Montagnes suivantes : expansion autour d'une montagne existante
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

    // Récupère toutes les cases contenant une montagne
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

    // Vérifie si la case est compatible avec une montagne
    private boolean canInitialise(Position pos,
            HashMap<Position, ArrayList<BoardElement>> map) {
        return movement.canEnter(map, pos, new CrossableByMountain());
    }

    // Ajoute une montagne dans la case
    private void addElement(HashMap<Position, ArrayList<BoardElement>> map, Position pos) {
        movement.addElement(map, pos, this);
    }

    // Les obstacles sont statiques → ajout simple à newMap
    @Override
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {
        newMap.computeIfAbsent(pos, k -> new ArrayList<>()).add(this);
    }
}
