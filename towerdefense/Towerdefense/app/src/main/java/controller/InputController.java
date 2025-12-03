package controller;

import javafx.scene.input.MouseEvent;
import util.Position;
import view.GameCanvas;

public class InputController {

    public void bindToCanvas(GameCanvas canvas, GameController controller) {

        // Gestion du survol (Hover) pour voir la case verte/rouge
        canvas.setOnMouseMoved(e -> {
            Position gridPos = canvas.screenToWorld(e.getX(), e.getY());
            // On vérifie que la position est valide (dans la map)
            if (gridPos != null) {
                canvas.setHoverCell(gridPos);
                controller.refreshView();
            }
        });

        // Gestion du Clic (Placement de tour)
        canvas.setOnMouseClicked(e -> {
            handleMouseClickEvent(e, canvas, controller);
        });
    }

    private void handleMouseClickEvent(MouseEvent event, GameCanvas canvas, GameController controller) {
        // Conversion propre Pixels -> Grille
        Position gridPos = canvas.screenToWorld(event.getX(), event.getY());

        if (gridPos != null) {
            controller.onMapClicked(gridPos);
        }
    }
}