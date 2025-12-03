package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import model.GameState;

public class HudView extends VBox {

    private final Label coinsLabel;
    private final Label waveLabel;
    private final Label healthLabel;
    private final Button startWaveButton;

    private Runnable onStartWaveAction;

    public HudView() {
        this.setSpacing(15);
        this.setPadding(new Insets(10));
        this.setAlignment(Pos.TOP_CENTER);
        this.setStyle("-fx-background-color: #222; -fx-border-color: black; -fx-border-width: 0 0 0 2;");
        this.setPrefWidth(200);

        Label title = new Label("État du Jeu");
        title.setTextFill(javafx.scene.paint.Color.LIGHTGRAY);
        title.setFont(new Font("Arial", 18));

        coinsLabel = createStatLabel("Coins: 0");
        coinsLabel.setTextFill(javafx.scene.paint.Color.GOLD);

        healthLabel = createStatLabel("PV Maison: 0");
        healthLabel.setTextFill(javafx.scene.paint.Color.TOMATO);

        waveLabel = createStatLabel("Vague: 0");
        waveLabel.setTextFill(javafx.scene.paint.Color.LIGHTBLUE);

        startWaveButton = new Button("Lancer Vague !");
        startWaveButton.setPrefWidth(160);
        startWaveButton.setPrefHeight(40);
        startWaveButton.setStyle("-fx-base: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        startWaveButton.setOnAction(e -> {
            if (onStartWaveAction != null)
                onStartWaveAction.run();
        });

        this.getChildren().addAll(title, waveLabel, healthLabel, coinsLabel, startWaveButton);
    }

    private Label createStatLabel(String text) {
        Label l = new Label(text);
        l.setFont(new Font("Consolas", 16));
        return l;
    }

    public void setOnStartWaveAction(Runnable action) {
        this.onStartWaveAction = action;
    }

    public void update(GameState state) {
        coinsLabel.setText("Coins: " + state.getEconomy().getCoins());
        waveLabel.setText("Vague: " + (state.getCurrentWaveIndex() + 1));
        healthLabel.setText("PV Maison: " + state.getHouse().getHealth());

        // CORRECTION : On se base sur le flag explicite dans GameState
        if (state.isWaveActive()) {
            startWaveButton.setDisable(true);
            startWaveButton.setText("En cours...");
        } else {
            startWaveButton.setDisable(false);
            startWaveButton.setText("Lancer Vague !");
        }
    }
}