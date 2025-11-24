package model.services;

import model.Visitor.FireFinder;
import model.elements.BoardElement;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service responsable des actions d'un pompier :
 * - se déplacer
 * - éteindre les feux au contact
 * 
 * Ce service est utilisé par FireFighter et MotorizedFireFighter.
 * Il applique SRP : il gère uniquement l'extinction, pas le déplacement
 * (le déplacement est fait via MovementService).
 */
public class FireExtinguishService {

    private final FireFinder fireFinder = new FireFinder(); // Visitor pour détecter les feux
    private final MovementService movement; // Dépendance injectée

    public FireExtinguishService(MovementService movement) {
        this.movement = movement;
    }

    /**
     * Déplace un pompier d'une seule case et éteint :
     * - le feu de la case destination
     * - les feux adjacents
     */
    public void moveOneAndExtinguish(World world,
            Position newPos,
            BoardElement firefighter,
            HashMap<Position, ArrayList<BoardElement>> current,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        // Place le pompier sur la nouvelle case
        movement.addElement(newMap, newPos, firefighter);

        // La case est marquée comme "éteinte"
        ext.add(newPos);

        // Liste des positions où il y a du feu
        List<Position> fires = firePositions(current);

        // On éteint aussi les feux dans les cases voisines
        ext.addAll(world.neighbors(newPos).stream()
                .filter(fires::contains)
                .toList());
    }

    /**
     * Déplace un pompier motorisé de deux cases et applique l'extinction :
     * - sur les deux positions traversées
     * - sur les voisins des deux positions
     */
    public void moveTwoAndExtinguish(World world,
            List<Position> positions,
            BoardElement firefighter,
            HashMap<Position, ArrayList<BoardElement>> current,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        // La case finale est positions.get(1)
        movement.addElement(newMap, positions.get(1), firefighter);

        // Les deux cases traversées doivent aussi éteindre les feux
        ext.addAll(positions);

        List<Position> fires = firePositions(current);

        // Extinction sur voisins de chaque case traversée
        for (Position p : positions) {
            ext.addAll(world.neighbors(p).stream()
                    .filter(fires::contains)
                    .toList());
        }
    }

    /**
     * Retourne toutes les positions de la carte contenant un feu.
     * Utilise le Visitor FireFinder.
     */
    private List<Position> firePositions(HashMap<Position, ArrayList<BoardElement>> map) {
        List<Position> list = new ArrayList<>();

        for (Map.Entry<Position, ArrayList<BoardElement>> entry : map.entrySet()) {
            for (BoardElement el : entry.getValue()) {
                if (el.accept(fireFinder)) {
                    list.add(entry.getKey());
                    break;
                }
            }
        }
        return list;
    }
}
