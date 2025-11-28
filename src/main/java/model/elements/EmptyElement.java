package model.elements;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Représente une case vide visuellement.
 * Ne participe pas à la simulation.
 */
public class EmptyElement implements BoardElement {

    private static final Image IMG = new Image("/view/images/empty.png");

    @Override
    public Image getImage() {
        return IMG;
    }

    /**
     * Une case vide n'est pertinente pour aucun Visitor.
     */
    @Override
    public Boolean accept(Visitor visitor) {
        return null;
    }

    /**
     * Aucun comportement particulier :
     * la case vide n’est jamais placée explicitement.
     */
    @Override
    public void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {
    }

    /**
     * Ne fait rien dans la simulation.
     */
    @Override
    public void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {
    }

    @Override
    public int getLayer() {
        return -1;
    }
}
