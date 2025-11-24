package model.services;

import model.Visitor.Visitor;
import model.elements.BoardElement;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

public class MovementService {

    public void addElement(HashMap<Position, ArrayList<BoardElement>> map,
            Position pos,
            BoardElement element) {
        map.computeIfAbsent(pos, k -> new ArrayList<>()).add(element);
    }

    public boolean canEnter(HashMap<Position, ArrayList<BoardElement>> map,
            Position pos,
            Visitor crossableVisitor) {
        if (!map.containsKey(pos)) {
            return true;
        }
        for (BoardElement el : map.get(pos)) {
            if (!el.accept(crossableVisitor)) {
                return false;
            }
        }
        return true;
    }
}
