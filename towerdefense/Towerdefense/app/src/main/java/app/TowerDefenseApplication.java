package app;

import controller.GameController;
import controller.InputController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Game;
import model.wave.WaveConfig;
import model.world.GameMap;
import view.GameCanvas;
import view.HudView;
import view.TowerSelectionPanel;

import java.util.List;

public class TowerDefenseApplication extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Modèle
        GameMap map = GameMap.sampleMap();
        List<WaveConfig> waves = GameMap.sampleWaves();
        Game game = new Game(map, map.getHouse(), waves, 250);

        // 2. Vues
        // On initialise avec une taille par défaut, mais le binding fera le reste
        GameCanvas canvas = new GameCanvas(1600, 1080);
        HudView hud = new HudView();
        TowerSelectionPanel towerPanel = new TowerSelectionPanel();

        // 3. Layout (Sidebar)
        VBox rightSidebar = new VBox(20);
        rightSidebar.setPadding(new Insets(10));
        rightSidebar.setStyle("-fx-background-color: #222;");
        rightSidebar.setPrefWidth(250); // Largeur fixe pour la sidebar
        rightSidebar.setMinWidth(250); // On empêche de la réduire trop
        rightSidebar.getChildren().addAll(hud, towerPanel);

        // 4. Layout Racine
        BorderPane root = new BorderPane();
        root.setCenter(canvas);
        root.setRight(rightSidebar);

        // La largeur du canvas = Largeur fenêtre - Largeur sidebar
        canvas.widthProperty().bind(root.widthProperty().subtract(rightSidebar.widthProperty()));
        // La hauteur du canvas = Hauteur fenêtre
        canvas.heightProperty().bind(root.heightProperty());

        // Redessiner quand la taille change
        canvas.widthProperty().addListener(o -> canvas.render(game.getState()));
        canvas.heightProperty().addListener(o -> canvas.render(game.getState()));
        // ---------------------------------------------

        // 5. Contrôleur
        InputController input = new InputController();
        GameController controller = new GameController(game, canvas, hud, towerPanel, input);
        controller.initialize();
        controller.startGameLoop();

        Scene scene = new Scene(root);
        try {
            scene.getStylesheets().add(getClass().getResource("/view/style.css").toExternalForm());
        } catch (Exception e) {
        }

        stage.setScene(scene);
        stage.setTitle("Tower Defense - Final");
        stage.setMaximized(true);
        stage.show();
    }
}