package model.world;

import model.Board;
import model.Visitor.FireFinder;
import model.elements.BoardElement;
import model.initialization.Director;
import model.initialization.GameBuilder;
import util.Position;

import java.util.*;

public class GameBoard implements Board, World {
    static int columnCount;
    static int rowCount;
    private final int initialFireCount;
    private final int initialFirefighterCount;
    private final int initialCloudCount;
    private final int initialMotorizedFireFighterCount;
    private final int initialMountainCount;
    private final int initialRoadCount;
    private final int initialRockeryCount;

    private int step = 0;
    public HashMap<Position, ArrayList<BoardElement>> elementPosition = new HashMap<>();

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

    @Override
    public Position randomPosition() {
        return new Position(
                rng().nextInt(rowCount),
                rng().nextInt(columnCount));
    }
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

    public GameBoard(int columnCount, int rowCount, int initialFireCount, int initialFirefighterCount,
            int initialCloudCount,
            int initialMotorizedFireFighterCount, int initialMountainCount, int initialRoadCount,
            int initialRockeryCount) {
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

    public void initializeElements() {
        elementPosition.clear();
        Director director = new Director(new GameBuilder(this,elementPosition));
        director.constructGame(initialFireCount, initialFirefighterCount, initialCloudCount,
                initialMotorizedFireFighterCount,
                initialMountainCount, initialRoadCount, initialRockeryCount);
    }

    @Override
    public void updateToNextGeneration() {
        HashMap<Position, ArrayList<BoardElement>> newElementPosition = new HashMap<>();
        ArrayList<Position> extinguishPosition = new ArrayList<>();
        for (Map.Entry<Position, ArrayList<BoardElement>> entry : elementPosition.entrySet()) {
            for (BoardElement element : entry.getValue()) {

                if (!element.accept(new FireFinder())) {

                    element.update(this, entry.getKey(), newElementPosition, extinguishPosition);
                }
            }
        }
        for (Map.Entry<Position, ArrayList<BoardElement>> entry : elementPosition.entrySet()) {
            for (BoardElement element : entry.getValue()) {
                if (element.accept(new FireFinder())) {
                    element.update(this, entry.getKey(), newElementPosition, extinguishPosition);
                }
            }
        }
        elementPosition.clear();
        extinguishPosition.clear();
        for (Map.Entry<Position, ArrayList<BoardElement>> entry : newElementPosition.entrySet()) {

            if (elementPosition.containsKey(entry.getKey())) {
                elementPosition.get(entry.getKey()).addAll(entry.getValue());
            } else {
                elementPosition.put(entry.getKey(), entry.getValue());
            }
        }
        step++;

    }

    @Override
    public void reset() {
        step = 0;
        elementPosition.clear();
        initializeElements();
    }

    @Override
    public int stepNumber() {
        return step;
    }

    
}
