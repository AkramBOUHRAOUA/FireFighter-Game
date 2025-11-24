package model.world;

import util.Position;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import model.elements.BoardElement;

public interface World {

    int rowCount();

    int columnCount();

    // voisins d'une case
    ArrayList<Position> neighbors(Position position);

    // accéder à l’état courant
    HashMap<Position, ArrayList<BoardElement>> getElementPosition();

    // éventuellement : un random position plus propre
    Position randomPosition();

    // voisin le plus proche d'un feu

    default Random rng(){
        return new Random();
    }

    int stepNumber();

}
