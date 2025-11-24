package model.elements;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

public class EmptyElement implements BoardElement {

    private static final Image IMG = new Image("/view/images/empty.png");

    @Override
    public Image getImage() {
        return IMG;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        return null;
    }

    @Override
    public void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {

    }

    @Override
    public void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition, ArrayList<Position> extinguishPosition) {

    }
}
