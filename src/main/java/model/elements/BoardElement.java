package model.elements;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.world.World;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Élément générique présent sur le plateau.
 * Tous les objets visibles dans la grille héritent de cette interface.
 */
public interface BoardElement {

    /**
     * Image utilisée pour l'affichage.
     */
    Image getImage();

    /**
     * Applique un Visitor (détermine si l'objet est traversable,
     * est un feu, est un rocher… selon le Visitor utilisé).
     */
    Boolean accept(Visitor visitor);

    /**
     * Placement initial de l’élément dans la grille.
     * Par défaut : ne fait rien → redéfini par les éléments dynamiques ou
     * obstacles.
     */
    default void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {
    }

    /**
     * Mise à jour à chaque tour de simulation.
     * Par défaut : ne fait rien → redéfini par les éléments dynamiques (feu,
     * pompiers…).
     */
    default void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition) {
    }

    default int getLayer() {
        return 0; // par défaut : sol
    }

}
