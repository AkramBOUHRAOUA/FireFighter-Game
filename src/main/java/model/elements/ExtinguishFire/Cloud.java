package model.elements.ExtinguishFire;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.elements.DynamicElement;
import model.world.World;
import util.Position;

import java.util.*;

public class Cloud implements DynamicElement {

    // Image représentant le nuage
    private static final Image IMAGE = new Image("/view/images/cloud.png");

    public Cloud() {
    }

    @Override
    public Image getImage() {
        return IMAGE;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        // Le visiteur décide comment traiter un Cloud (traversable ou non, etc.)
        return visitor.visit(this);
    }

    @Override
    public void initialize(World world,
            HashMap<Position, ArrayList<BoardElement>> map) {
        // Placement initial aléatoire dans une case du monde
        Position pos = world.randomPosition();
        map.computeIfAbsent(pos, k -> new ArrayList<>()).add(this);
    }

    @Override
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        // Récupère les voisins de la case actuelle
        List<Position> neighbors = world.neighbors(pos);

        // Se déplace dans une case voisine aléatoire
        Position newPos = neighbors.get(new Random().nextInt(neighbors.size()));

        // Ajoute le nuage dans sa nouvelle position
        newMap.computeIfAbsent(newPos, k -> new ArrayList<>()).add(this);

        // Indique que la case est affectée ou occupée
        ext.add(newPos);
    }
    @Override
public int getLayer() { return 3; }

}
