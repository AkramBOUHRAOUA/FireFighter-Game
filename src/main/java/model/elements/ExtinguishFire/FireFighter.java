package model.elements.ExtinguishFire;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.services.FireExtinguishService;
import model.services.FirePathFinder;
import model.world.World;
import util.Position;

import java.util.*;

public class FireFighter extends FireFighters {

    private static final Image IMAGE = new Image("/view/images/firefighter.png");

    // Service pour trouver le chemin vers le feu
    private final FirePathFinder pathFinder;

    // Service qui gère l’extinction
    private final FireExtinguishService extinguishService;

    public FireFighter(FirePathFinder pathFinder,
            FireExtinguishService extinguishService) {
        this.pathFinder = pathFinder;
        this.extinguishService = extinguishService;
    }

    public FireFighter() {
        this(new FirePathFinder(),
                new FireExtinguishService(new model.services.MovementService()));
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
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        var map = world.getElementPosition();

        // Cherche la case voisine la plus proche du feu
        Position newPos = pathFinder.neighborClosestToFire(world, pos);

        // Empêche le feu sur la case actuelle
        ext.add(pos);

        // Si le pompier peut aller à la position idéale
        if (canMove(newPos, map, newMap)) {
            extinguishService.moveOneAndExtinguish(world, newPos, this, map, newMap, ext);
        } else {
            // Sinon, il essaie un autre voisin valide
            for (Position neigh : world.neighbors(pos)) {
                if (canMove(neigh, map, newMap)) {
                    extinguishService.moveOneAndExtinguish(world, neigh, this, map, newMap, ext);
                    return;
                }
            }
        }
    }
}
