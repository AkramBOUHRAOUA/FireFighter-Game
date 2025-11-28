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

    // Les obstacles ne bougent pas : ils restent à leur position
    public void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {

        newElementPosition
                .computeIfAbsent(position, k -> new ArrayList<>())
                .add(this);
    }

    @Override
    public int getLayer() {
        return 0;
    }
}
