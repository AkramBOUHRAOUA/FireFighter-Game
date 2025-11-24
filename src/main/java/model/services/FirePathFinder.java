package model.services;

import model.Visitor.FireFinder;
import model.elements.BoardElement;
import model.world.World;
import util.Position;

import java.util.*;

/**
 * Service chargé de trouver le chemin le plus rapide vers un feu.
 * Utilise un BFS (par couches) pour trouver la première case menant
 * au feu le plus proche.
 *
 * SRP : cette classe ne gère QUE la recherche de chemin.
 */
public class FirePathFinder {

    private final FireFinder fireFinder = new FireFinder();

    /**
     * Renvoie la case voisine de `from` qui permet d’aller le plus vite vers un
     * feu.
     * Si aucun feu n'est présent : le pompier reste immobile.
     */
    public Position neighborClosestToFire(World world, Position from) {

        HashMap<Position, ArrayList<BoardElement>> elementPosition = world.getElementPosition();

        // Collecte des positions où un feu existe
        Set<Position> firePositions = findFirePositions(elementPosition);

        if (firePositions.isEmpty()) {
            return from; // Aucun feu présent
        }

        // BFS à partir des voisins directs
        Set<Position> seen = new HashSet<>();
        Queue<Position> toVisit = new LinkedList<>();
        Map<Position, Position> firstMove = new HashMap<>();

        // Initialisation : les voisins directs sont les premiers déplacements possibles
        for (Position neigh : world.neighbors(from)) {
            toVisit.add(neigh);
            firstMove.put(neigh, neigh);
        }

        // BFS classique
        while (!toVisit.isEmpty()) {
            Position current = toVisit.poll();

            // Si un feu est trouvé : retourner le premier pas menant à ce feu
            if (firePositions.contains(current)) {
                return firstMove.get(current);
            }

            for (Position next : world.neighbors(current)) {
                if (seen.contains(next))
                    continue;

                seen.add(next);
                toVisit.add(next);
                firstMove.put(next, firstMove.get(current));
            }
        }

        // Aucun feu accessible
        return from;
    }

    /**
     * Renvoie toutes les positions contenant un feu.
     */
    private Set<Position> findFirePositions(HashMap<Position, ArrayList<BoardElement>> map) {
        Set<Position> firePositions = new HashSet<>();

        for (Map.Entry<Position, ArrayList<BoardElement>> entry : map.entrySet()) {
            for (BoardElement el : entry.getValue()) {
                if (el.accept(fireFinder)) {
                    firePositions.add(entry.getKey());
                    break;
                }
            }
        }
        return firePositions;
    }
}
