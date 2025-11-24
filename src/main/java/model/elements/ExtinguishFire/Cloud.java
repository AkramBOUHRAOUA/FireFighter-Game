package model.elements.ExtinguishFire;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.elements.DynamicElement;
import model.world.World;
import util.Position;

import java.util.*;

public class Cloud implements DynamicElement {

    private static final Image IMAGE = new Image("/view/images/cloud.png");

    public Cloud() {
    }

    @Override
    public Image getImage() {
        return IMAGE;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> map) {
        Position pos = world.randomPosition();
        map.computeIfAbsent(pos, k -> new ArrayList<>()).add(this);
    }

    @Override
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        List<Position> neighbors = world.neighbors(pos);
        Position newPos = neighbors.get(new Random().nextInt(neighbors.size()));

        newMap.computeIfAbsent(newPos, k -> new ArrayList<>()).add(this);
        ext.add(newPos);
    }
}
