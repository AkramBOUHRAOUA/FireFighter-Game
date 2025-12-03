package controller;

import javafx.animation.AnimationTimer;
import model.Game;
import model.GameState;
import model.entity.tower.Tower;
import util.Position;
import view.GameCanvas;
import view.HudView;
import view.TowerSelectionPanel;

public class GameController {

    private final Game game;
    private final GameCanvas canvas;
    private final HudView hudView;
    private final TowerSelectionPanel towerPanel;
    private final InputController inputController;

    private AnimationTimer gameLoop;
    private long lastFrameTimeNanos = 0L;

    private Class<? extends Tower> selectedTowerClass;
    private boolean isSellMode = false; 

    public GameController(Game game, GameCanvas canvas, HudView hudView,
            TowerSelectionPanel towerPanel, InputController inputController) {
        this.game = game;
        this.canvas = canvas;
        this.hudView = hudView;
        this.towerPanel = towerPanel;
        this.inputController = inputController;
    }

    public void initialize() {
        // 1. Sélection de construction
        towerPanel.setOnTowerSelected(towerClass -> {
            this.selectedTowerClass = towerClass;
            this.isSellMode = false; // On quitte le mode vente
        });

        // 2. Sélection du mode Vente
        towerPanel.setOnSellModeSelected(() -> {
            this.isSellMode = true;
            this.selectedTowerClass = null; // On ne construit pas
        });

        // 3. Bouton Lancer Vague
        hudView.setOnStartWaveAction(game::startNextWave);

        inputController.bindToCanvas(canvas, this);

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (lastFrameTimeNanos == 0L) {
                    lastFrameTimeNanos = now;
                    return;
                }
                double delta = (now - lastFrameTimeNanos) / 1_000_000_000.0;
                lastFrameTimeNanos = now;
                onUpdate(delta);
            }
        };
    }

    public void startGameLoop() {
        if (gameLoop != null)
            gameLoop.start();
    }

    private void onUpdate(double deltaTime) {
        double clampedDelta = util.Time.clampDelta(deltaTime);
        game.update(clampedDelta);
        refreshView();
    }

    public void refreshView() {
        GameState state = game.getState();
        canvas.render(state);
        hudView.update(state);
    }

    // Gestion du clic sur la carte
    public void onMapClicked(Position position) {
        // CAS 1 : Mode Vente
        if (isSellMode) {
            game.sellTowerAt(position);
            return;
        }

        // CAS 2 : Mode Construction
        if (selectedTowerClass != null) {
            game.handleTowerPlacement(selectedTowerClass, position);
        }
    }
}