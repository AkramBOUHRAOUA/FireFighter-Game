package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import model.elements.BoardElement;
import util.Position;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * A clean, improved grid for rendering BoardElements on a Canvas.
 * Handles drawing background tiles, elements, grid lines and borders.
 */
public class FirefighterGrid extends Canvas implements Grid<BoardElement> {

    private int squareWidth;
    private int squareHeight;
    private int columnCount;
    private int rowCount;

    /** Background tile used for empty cells */
    private Image grassTile;

    public FirefighterGrid() {
        // A "grass" tile — you can replace by any pixel-art tile you want
        this.grassTile = new Image("/view/images/empty.png");
    }

    // ------------------------------------------------------------
    // GRID DIMENSIONS
    // ------------------------------------------------------------

    @Override
    public void setDimensions(int columnCount, int rowCount, int squareWidth, int squareHeight) {
        this.columnCount = columnCount;
        this.rowCount = rowCount;
        this.squareWidth = squareWidth;
        this.squareHeight = squareHeight;

        setWidth(columnCount * squareWidth);
        setHeight(rowCount * squareHeight);
    }

    @Override
    public int columnCount() {
        return columnCount;
    }

    @Override
    public int rowCount() {
        return rowCount;
    }

    // ------------------------------------------------------------
    // RENDERING
    // ------------------------------------------------------------

    @Override
    public void repaint(HashMap<Position, ArrayList<BoardElement>> elementPositionGrid) {
        clear();
        drawCells(elementPositionGrid);
        drawGridLines();
        drawOuterBorder();
    }

    private void clear() {
        getGraphicsContext2D().clearRect(0, 0, getWidth(), getHeight());
    }

    /** Draws all cells (background + elements) */
    private void drawCells(HashMap<Position, ArrayList<BoardElement>> elements) {
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < columnCount; col++) {

                Position pos = new Position(row, col);

                // 1. fond (herbe)
                drawGrass(row, col);

                // 2. liste d’éléments sur cette case
                ArrayList<BoardElement> list = elements.get(pos);

                if (list != null && !list.isEmpty()) {
                    // trier par layer croissant : 0 = sol/obstacles, 1 = feu, 2 = pompiers, etc.
                    list.sort((a, b) -> Integer.compare(a.getLayer(), b.getLayer()));

                    // dessiner chaque élément dans l’ordre
                    for (BoardElement element : list) {
                        drawElement(element, row, col);
                    }
                }
            }
        }
    }

    private void drawGrass(int row, int col) {
        double x = col * squareWidth;
        double y = row * squareHeight;

        getGraphicsContext2D().drawImage(
                grassTile,
                x,
                y,
                squareWidth,
                squareHeight);
    }

    private void drawElement(BoardElement element, int row, int col) {
        double x = col * squareWidth;
        double y = row * squareHeight;

        getGraphicsContext2D().drawImage(
                element.getImage(),
                x,
                y,
                squareWidth,
                squareHeight);
    }

    // ------------------------------------------------------------
    // GRID LINES & BORDER
    // ------------------------------------------------------------

    /** Draw fine grid lines */
    private void drawGridLines() {
        var gc = getGraphicsContext2D();
        gc.setStroke(Color.rgb(40, 40, 40, 0.35)); // smooth gray lines

        // Vertical lines
        for (int col = 0; col <= columnCount; col++) {
            double x = col * squareWidth;
            gc.strokeLine(x, 0, x, rowCount * squareHeight);
        }

        // Horizontal lines
        for (int row = 0; row <= rowCount; row++) {
            double y = row * squareHeight;
            gc.strokeLine(0, y, columnCount * squareWidth, y);
        }
    }

    /** Draw outer thick border */
    private void drawOuterBorder() {
        var gc = getGraphicsContext2D();
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(3);

        gc.strokeRect(
                0,
                0,
                columnCount * squareWidth,
                rowCount * squareHeight);
    }
}
