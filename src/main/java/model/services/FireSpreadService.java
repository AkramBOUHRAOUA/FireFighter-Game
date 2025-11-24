package model.services;

import java.util.ArrayList;
import java.util.HashMap;

import model.Visitor.CrossableByFire;
import model.Visitor.RockeryFinder;
import model.elements.BoardElement;
import model.elements.Flammable.Fire;
import model.world.World;
import util.Position;

/**
 * Service responsable du comportement du feu :
 * - maintenir le feu existant
 * - décider s’il doit se propager
 * - propager le feu aux cases voisines
 *
 * SRP : cette classe gère UNIQUEMENT la propagation.
 */
public class FireSpreadService {

    private final MovementService movement;
    private final CrossableByFire crossable = new CrossableByFire(); // Visitor pour vérifier traversabilité
    private final RockeryFinder rockeryFinder = new RockeryFinder(); // Visitor pour savoir si case = rocaille

    public FireSpreadService(MovementService movement) {
        this.movement = movement;
    }

    /**
     * Ajoute le feu à la même position dans la nouvelle carte
     * si la case est compatible avec sa présence.
     */
    public void keepCurrentFire(World world,
            Position pos,
            Fire fire,
            HashMap<Position, ArrayList<BoardElement>> newMap) {

        if (movement.canEnter(newMap, pos, crossable)) {
            movement.addElement(newMap, pos, fire);
        }
    }

    /**
     * Gère la propagation du feu selon les règles :
     * - se propage un tour sur deux (pair) normalement
     * - dans un Rockery : se propage après 4 tours
     */
    public void spreadIfNeeded(World world,
            Position pos,
            Fire fire,
            int turns,
            HashMap<Position, ArrayList<BoardElement>> current,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> extinguishPositions) {

        boolean inRockery = isInRockery(pos, current);

        // Conditions de propagation
        boolean mustSpread = (!inRockery && world.stepNumber() % 2 == 0) || // feu normal : un tour sur deux
                (inRockery && turns == 4); // rocher : propagation lente

        if (!mustSpread)
            return;

        // Propagation dans les cases voisines valides
        for (Position neigh : world.neighbors(pos)) {

            if (extinguishPositions.contains(neigh))
                continue;

            if (movement.canEnter(newMap, neigh, crossable)) {
                movement.addElement(newMap, neigh, fire);
            }
        }
    }

    /**
     * Vérifie si un feu est situé sur une case de rocaille.
     */
    private boolean isInRockery(Position pos,
            HashMap<Position, ArrayList<BoardElement>> map) {

        if (!map.containsKey(pos))
            return false;

        for (BoardElement el : map.get(pos)) {
            if (el.accept(rockeryFinder)) {
                return true;
            }
        }
        return false;
    }
}
