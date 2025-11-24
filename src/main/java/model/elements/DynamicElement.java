package model.elements;

import java.util.ArrayList;
import java.util.HashMap;

import model.world.World;
import util.Position;

/**
 * Représente un élément dynamique du plateau :
 * Feu, Cloud, FireFighter, MotorizedFireFighter.
 * Ces éléments doivent obligatoirement définir initialize() et update().
 */
public interface DynamicElement extends BoardElement {

    /**
     * Placement initial obligatoire pour les éléments dynamiques.
     */
    @Override
    void initialize(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition);

    /**
     * Mise à jour obligatoire : déplacement, propagation, action…
     */
    @Override
    void update(World world, Position position,
            HashMap<Position, ArrayList<BoardElement>> newElementPosition,
            ArrayList<Position> extinguishPosition);
}
