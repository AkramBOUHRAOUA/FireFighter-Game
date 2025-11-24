package model.services;

import model.Visitor.Visitor;
import model.elements.BoardElement;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Service générique de déplacement :
 * - ajoute un élément à une position
 * - vérifie si un élément peut entrer dans une case
 *
 * SRP : ne s’occupe QUE de la logique de mouvement / collision.
 */
public class MovementService {

    /**
     * Ajoute un élément à une case donnée.
     */
    public void addElement(HashMap<Position, ArrayList<BoardElement>> map,
            Position pos,
            BoardElement element) {
        map.computeIfAbsent(pos, k -> new ArrayList<>()).add(element);
    }

    /**
     * Vérifie si un élément peut entrer dans une case
     * selon le Visitor donné (CrossableByFire, CrossableByFirefighter…)
     */
    public boolean canEnter(HashMap<Position, ArrayList<BoardElement>> map,
            Position pos,
            Visitor crossableVisitor) {

        if (!map.containsKey(pos))
            return true;

        for (BoardElement el : map.get(pos)) {
            if (!el.accept(crossableVisitor)) {
                return false;
            }
        }
        return true;
    }
}
