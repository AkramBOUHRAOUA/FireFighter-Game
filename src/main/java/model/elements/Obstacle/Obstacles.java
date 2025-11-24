package model.elements.Obstacle;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.elements.StaticElement;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

public abstract class Obstacles implements StaticElement {
    public abstract Image getImage();

    public abstract Boolean accept(Visitor visitor);

    public void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {
        if (newElementPosition.containsKey(position))
            newElementPosition.get(position).add(this);
        else {
            ArrayList<BoardElement> boardElements = new ArrayList<>();
            boardElements.add(this);
            newElementPosition.put(position, boardElements);
        }
    }

}
