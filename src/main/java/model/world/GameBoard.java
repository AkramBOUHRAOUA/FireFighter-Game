package model.world;

import model.Board;
import model.Visitor.FireFinder;
import model.elements.BoardElement;
import model.initialization.Director;
import model.initialization.GameBuilder;
import util.Position;

import java.util.*;

/**
 * GameBoard représente le monde de la simulation sous forme d'une grille.
 * 
 * RESPONSABILITÉ (SRP / SOLID) :
 * - stocker l'état du monde (éléments à chaque position)
 * - orchestrer l'évolution du monde à chaque génération
 * - gérer l’initialisation via le pattern BUILDER (GameBuilder + Director)
 * 
 * PATTERNS UTILISÉS :
 * - BUILDER : initialisation configurable du contenu de la carte.
 * - STRATEGY indirect : grâce aux services injectés dans les éléments.
 * - VISITOR : pour identifier les types d’éléments (ex : FireFinder).
 */
public class GameBoard implements Board, World {

    // Dimensions statiques du plateau
    static int columnCount;
    static int rowCount;

    // Paramètres initiaux du monde
    private final int initialFireCount;
    private final int initialFirefighterCount;
    private final int initialCloudCount;
    private final int initialMotorizedFireFighterCount;
    private final int initialMountainCount;
    private final int initialRoadCount;
    private final int initialRockeryCount;

    // Numéro de la génération courante
    private int step = 0;

    // Carte : Position -> liste d’éléments
    public HashMap<Position, ArrayList<BoardElement>> elementPosition = new HashMap<>();

    /**
     * Retourne la map complète des éléments.
     */
    public HashMap<Position, ArrayList<BoardElement>> getElementPosition() {
        return elementPosition;
    }

    @Override
    public int rowCount() {
        return GameBoard.rowCount;
    }

    @Override
    public int columnCount() {
        return GameBoard.columnCount;
    }

    /**
     * Retourne une position aléatoire dans la grille.
     */
    @Override
    public Position randomPosition() {
        return new Position(
                rng().nextInt(rowCount),
                rng().nextInt(columnCount));
    }

    /**
     * Retourne les 4 voisins orthogonaux d'une case.
     */
    @Override
    public ArrayList<Position> neighbors(Position position) {
        ArrayList<Position> list = new ArrayList<>();

        if (position.row() > 0)
            list.add(new Position(position.row() - 1, position.column()));
        if (position.column() > 0)
            list.add(new Position(position.row(), position.column() - 1));
        if (position.row() < rowCount - 1)
            list.add(new Position(position.row() + 1, position.column()));
        if (position.column() < columnCount - 1)
            list.add(new Position(position.row(), position.column() + 1));

        return list;
    }

    /**
     * Constructeur : stocke les paramètres de génération initiale.
     */
    public GameBoard(int columnCount, int rowCount, int initialFireCount, int initialFirefighterCount,
            int initialCloudCount, int initialMotorizedFireFighterCount,
            int initialMountainCount, int initialRoadCount, int initialRockeryCount) {

        GameBoard.columnCount = columnCount;
        GameBoard.rowCount = rowCount;

        this.initialFireCount = initialFireCount;
        this.initialFirefighterCount = initialFirefighterCount;
        this.initialCloudCount = initialCloudCount;
        this.initialMotorizedFireFighterCount = initialMotorizedFireFighterCount;
        this.initialMountainCount = initialMountainCount;
        this.initialRoadCount = initialRoadCount;
        this.initialRockeryCount = initialRockeryCount;
    }

    /**
     * Initialise complètement le plateau à partir des paramètres initiaux
     * via le pattern BUILDER (Director + GameBuilder).
     */
    public void initializeElements() {
        elementPosition.clear();

        Director director = new Director(new GameBuilder(this, elementPosition));
        director.constructGame(initialFireCount,
                initialFirefighterCount,
                initialCloudCount,
                initialMotorizedFireFighterCount,
                initialMountainCount,
                initialRoadCount,
                initialRockeryCount);
    }

    /**
     * Fait évoluer la simulation d'un pas :
     * 1. On crée une nouvelle carte (newElementPosition)
     * 2. On met à jour d'abord les éléments NON FEUX
     * 3. Puis on met à jour les éléments FEUX (gestion spéciale)
     * 4. On remplace l'ancienne carte par la nouvelle
     *
     * Important : l'ordre est crucial pour éviter que les feux bougent avant les
     * pompiers.
     */
    @Override
    public void updateToNextGeneration() {

        HashMap<Position, ArrayList<BoardElement>> newElementPosition = new HashMap<>();
        ArrayList<Position> extinguishPosition = new ArrayList<>();

        FireFinder fireFinder = new FireFinder();

        // 1. Mise à jour des éléments NON FEUX
        for (Map.Entry<Position, ArrayList<BoardElement>> entry : elementPosition.entrySet()) {
            for (BoardElement element : entry.getValue()) {

                if (!element.accept(fireFinder)) {
                    element.update(this, entry.getKey(), newElementPosition, extinguishPosition);
                }
            }
        }

        // 2. Mise à jour des FEUX
        for (Map.Entry<Position, ArrayList<BoardElement>> entry : elementPosition.entrySet()) {
            for (BoardElement element : entry.getValue()) {

                if (element.accept(fireFinder)) {
                    element.update(this, entry.getKey(), newElementPosition, extinguishPosition);
                }
            }
        }

        // 3. Remplacement de l’ancienne carte
        elementPosition.clear();
        extinguishPosition.clear();

        for (Map.Entry<Position, ArrayList<BoardElement>> entry : newElementPosition.entrySet()) {
            elementPosition.put(entry.getKey(), entry.getValue());
        }

        step++;
    }

    /**
     * Réinitialise complètement la simulation.
     */
    @Override
    public void reset() {
        step = 0;
        elementPosition.clear();
        initializeElements();
    }

    /**
     * Numéro de la génération actuelle.
     */
    @Override
    public int stepNumber() {
        return step;
    }
}
