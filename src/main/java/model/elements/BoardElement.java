package model.elements;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

public interface BoardElement {

    Image getImage();

    Boolean accept(Visitor visitor);

    // le “monde” et la map d'éléments
    default void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition){}

    default void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {}
}
