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

    // Nombre de tours écoulés depuis la création de ce feu
    private int turns = 0;

    // Image utilisée pour afficher le feu
    private static final Image IMAGE = new Image("/view/images/fire.png");

    // Services responsables de la logique métier
    private final MovementService movementService;
    private final FireSpreadService spreadService;

    // Injection de dépendances
    public Fire(MovementService movementService, FireSpreadService spreadService) {
        this.movementService = movementService;
        this.spreadService = spreadService;
    }

    // Constructeur par défaut utilisé par le GameBuilder
    public Fire() {
        this(new MovementService(), new FireSpreadService(new MovementService()));
    }

    @Override
    public Image getImage() {
        return IMAGE;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        // Le Visitor décide si un élément est traversable ou pertinent
        return visitor.visit(this);
    }

    // Placement initial du feu dans une case valide
    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> elementPosition) {

        Position pos = world.randomPosition();

        // On doit trouver une case où le feu peut entrer (selon le visitor)
        while (!movementService.canEnter(elementPosition, pos, new CrossableByFire())) {
            pos = world.randomPosition();
        }

        // Ajoute le feu dans la map
        movementService.addElement(elementPosition, pos, this);

        // Le feu a "vécu" un premier tour
        turns++;
    }

    // Mise à jour du feu à chaque tick
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> extinguishPositions) {

        // Un tour de vie supplémentaire
        turns++;

        // Si cette case doit être éteinte, le feu ne se propage pas
        if (extinguishPositions.contains(pos))
            return;

        // Le feu reste dans sa case actuelle
        spreadService.keepCurrentFire(world, pos, this, newMap);

        // Récupère l'état du plateau avant mise à jour
        HashMap<Position, ArrayList<BoardElement>> current = world.getElementPosition();

        // Gestion de la propagation selon les règles (tour pair, rocher, etc.)
        spreadService.spreadIfNeeded(world, pos, this, turns, current, newMap, extinguishPositions);
    }

    @Override
    public int getLayer() {
        return 1;
    }

}
