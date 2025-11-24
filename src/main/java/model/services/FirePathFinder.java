package model.services;

import model.Visitor.FireFinder;
import model.elements.BoardElement;
import model.world.World;
import util.Position;

import java.util.*;

public class FirePathFinder {

    private final FireFinder fireFinder = new FireFinder();

    /**
     * Calcule, par BFS, la case voisine de `from` qui mène le plus vite à un feu.
     * Si aucun feu n'existe, on retourne simplement from.
     */
    public Position neighborClosestToFire(World world, Position from) {

        HashMap<Position, ArrayList<BoardElement>> elementPosition = world.getElementPosition();

        // 1) Récupérer toutes les positions contenant du feu
        Set<Position> firePositions = findFirePositions(elementPosition);

        if (firePositions.isEmpty()) {
            // Aucun feu -> on ne bouge pas
            return from;
        }

        // 2) BFS à partir des voisins de "from"
        Set<Position> seen = new HashSet<>();
        Queue<Position> toVisit = new LinkedList<>();
        Map<Position, Position> firstMove = new HashMap<>();

        for (Position neigh : world.neighbors(from)) {
            toVisit.add(neigh);
            firstMove.put(neigh, neigh); // premier mouvement depuis 'from'
        }

        while (!toVisit.isEmpty()) {
            Position current = toVisit.poll();

            if (firePositions.contains(current)) {
                // On a trouvé un feu -> on renvoie le premier mouvement menant à ce feu
                return firstMove.get(current);
            }

            for (Position next : world.neighbors(current)) {
                if (seen.contains(next)) {
                    continue;
                }
                seen.add(next);
                toVisit.add(next);
                // On propage le premier coup associé
                firstMove.put(next, firstMove.get(current));
            }
        }

        // Aucun chemin vers un feu -> rester sur place
        return from;
    }

    private Set<Position> findFirePositions(HashMap<Position, ArrayList<BoardElement>> elementPosition) {
        Set<Position> firePositions = new HashSet<>();

        for (Map.Entry<Position, ArrayList<BoardElement>> entry : elementPosition.entrySet()) {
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
