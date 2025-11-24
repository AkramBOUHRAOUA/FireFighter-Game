package view;

import javafx.scene.canvas.Canvas;
import model.elements.BoardElement;
import util.Position;
import java.util.ArrayList;
import java.util.HashMap;

public class FirefighterGrid extends Canvas implements Grid<model.elements.BoardElement> {

    private void paintElementAtPosition(ArrayList<BoardElement> elementsAtPosition, Position position) {
        paintSquare(position.row(), position.column(), elementsAtPosition);
    }

    private void paintSquare(int row, int column, ArrayList<BoardElement> elementsAtPosition) {
        if (elementsAtPosition == null || elementsAtPosition.isEmpty())
            return;

        double x = column * squareWidth;
        double y = row * squareHeight;

        BoardElement top = elementsAtPosition.get(elementsAtPosition.size() - 1);

        getGraphicsContext2D().drawImage(
                top.getImage(),
                x,
                y,
                squareWidth,
                squareHeight);
    }

    private int squareWidth;
    private int squareHeight;
    private int columnCount;
    private int rowCount;

    @Override
    public void repaint(HashMap<Position, ArrayList<BoardElement>> elementPositionGrid) {
        clear();
        paint(elementPositionGrid);
        paintLines();
    }

    private void clear() {
        getGraphicsContext2D().clearRect(0, 0, getWidth(), getHeight());
    }

    private void paint(HashMap<Position, ArrayList<BoardElement>> elementPositionGrid) {
        for (int column = 0; column < columnCount; column++)
            for (int row = 0; row < rowCount; row++) {
                paintElementAtPosition(elementPositionGrid.get(new Position(row, column)), new Position(row, column));
            }
    }

    public int columnCount() {
        return columnCount;
    }

    public int rowCount() {
        return rowCount;
    }

    @Override
    public void setDimensions(int columnCount, int rowCount, int squareWidth, int squareHeight) {
        this.squareWidth = squareWidth;
        this.squareHeight = squareHeight;
        this.columnCount = columnCount;
        this.rowCount = rowCount;
    }

    private void paintLines() {
        paintHorizontalLines();
        paintVerticalLines();
    }

    private void paintVerticalLines() {
        for (int column = 0; column < columnCount; column++)
            getGraphicsContext2D().strokeLine(column * squareWidth, 0, column * squareWidth, getHeight());
    }

    private void paintHorizontalLines() {
        for (int row = 0; row < rowCount; row++)
            getGraphicsContext2D().strokeLine(0, row * squareHeight, getWidth(), row * squareHeight);
    }

}