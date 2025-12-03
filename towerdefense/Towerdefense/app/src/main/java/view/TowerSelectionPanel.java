package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import model.entity.tower.ArcherTower;
import model.entity.tower.BarbarianTower;
import model.entity.tower.MageTower;
import model.entity.tower.Tower;

import java.util.function.Consumer;

public class TowerSelectionPanel extends VBox {

    private Consumer<Class<? extends Tower>> onTowerSelected;
    private Runnable onSellModeSelected;
    private Button activeBtn = null;

    public TowerSelectionPanel() {
        this.setSpacing(10);
        this.setPadding(new Insets(10));
        this.setStyle("-fx-background-color: #333; -fx-border-color: black; -fx-border-width: 0 0 0 2;");
        this.setPrefWidth(220); // Un peu plus large pour le texte "Coins"
        this.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Outils");
        title.setTextFill(javafx.scene.paint.Color.WHITE);
        title.setFont(new Font("Arial", 20));
        this.getChildren().add(title);

        createTowerButton("Curseur (Rien)", null, 0);

        Button sellBtn = new Button("VENDRE (70%)");
        sellBtn.setPrefWidth(180);
        sellBtn.setPrefHeight(40);
        sellBtn.setStyle("-fx-base: #c0392b; -fx-text-fill: white; -fx-font-weight: bold;");
        sellBtn.setOnAction(e -> {
            if (onSellModeSelected != null)
                onSellModeSelected.run();
            updateButtonStyle(sellBtn);
        });
        this.getChildren().add(sellBtn);

        Label buildTitle = new Label("Construire");
        buildTitle.setTextFill(javafx.scene.paint.Color.LIGHTGRAY);
        buildTitle.setPadding(new Insets(15, 0, 5, 0));
        this.getChildren().add(buildTitle);

        // --- CORRECTION DES PRIX ET TEXTES ---
        // Archer : 60 Coins
        createTowerButton("Archer", ArcherTower.class, 60);

        // Barbare : 80 Coins (C'était le souci d'affichage 50 vs réel)
        createTowerButton("Barbare", BarbarianTower.class, 80);

        // Mage : 120 Coins
        createTowerButton("Mage", MageTower.class, 120);
    }

    private void createTowerButton(String name, Class<? extends Tower> towerClass, int cost) {
        // Changement de $ vers Coins
        String label = (cost > 0) ? name + "\n(" + cost + " Coins)" : name;

        Button btn = new Button(label);
        btn.setPrefWidth(180);
        btn.setPrefHeight(60);
        btn.setStyle("-fx-base: #555; -fx-text-fill: white; -fx-font-size: 14px;");

        btn.setOnAction(e -> {
            if (onTowerSelected != null)
                onTowerSelected.accept(towerClass);
            updateButtonStyle(btn);
        });

        this.getChildren().add(btn);
    }

    private void updateButtonStyle(Button clickedBtn) {
        if (activeBtn != null) {
            if (activeBtn.getText().contains("VENDRE")) {
                activeBtn.setStyle("-fx-base: #c0392b; -fx-text-fill: white; -fx-font-weight: bold;");
            } else {
                activeBtn.setStyle("-fx-base: #555; -fx-text-fill: white; -fx-font-size: 14px;");
            }
        }
        activeBtn = clickedBtn;
        activeBtn.setStyle("-fx-base: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
    }

    public void setOnTowerSelected(Consumer<Class<? extends Tower>> callback) {
        this.onTowerSelected = callback;
    }

    public void setOnSellModeSelected(Runnable callback) {
        this.onSellModeSelected = callback;
    }
}