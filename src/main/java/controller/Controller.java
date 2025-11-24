package controller;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import model.elements.BoardElement;
import model.elements.EmptyElement;
import model.world.GameBoard;
import util.Position;
import view.Grid;

public class Controller {

  public static final int PERIOD_IN_MILLISECONDS = 100;
  @FXML
  public Button restartButton;
  @FXML
  public Button oneStepButton;
  @FXML
  public Label generationNumberLabel;
  @FXML
  private ToggleButton pauseToggleButton;
  @FXML
  private ToggleButton playToggleButton;

  @FXML
  private TextField fireCountField;
  @FXML
  private TextField firefighterCountField;
  @FXML
  private TextField cloudCountField;
  @FXML
  private TextField motorCountField;
  @FXML
  private TextField mountainCountField;
  @FXML
  private TextField roadCountField;
  @FXML
  private TextField rockeryCountField;

  @FXML
  private Grid<BoardElement> grid;
  private Timeline timeline;
  private GameBoard board;

  @FXML
  private void initialize() {
    initializePlayAndPauseToggleButtons();
    initializeTimeline();
  }

  @FXML
  private void applyParametersAction() {
    try {
      int fires = Integer.parseInt(fireCountField.getText().trim());
      int firefighters = Integer.parseInt(firefighterCountField.getText().trim());
      int clouds = Integer.parseInt(cloudCountField.getText().trim());
      int motors = Integer.parseInt(motorCountField.getText().trim());
      int mountains = Integer.parseInt(mountainCountField.getText().trim());
      int roads = Integer.parseInt(roadCountField.getText().trim());
      int rockery = Integer.parseInt(rockeryCountField.getText().trim());

      // On garde les dimensions actuelles de la grille
      int rows = board.rowCount();
      int cols = board.columnCount();

      // On remplace le board par un nouveau configuré avec ces paramètres
      board = new GameBoard(rows, cols,
          fires,
          firefighters,
          clouds,
          motors,
          mountains,
          roads,
          rockery);

      board.initializeElements();
      updateGenerationLabel(0);
      repaintGrid();

    } catch (NumberFormatException e) {
      Alert alert = new Alert(AlertType.ERROR);
      alert.setTitle("Invalid input");
      alert.setHeaderText("Please enter valid integer values");
      alert.setContentText("All parameters must be integers.");
      alert.showAndWait();
    }
  }

  private void initializePlayAndPauseToggleButtons() {
    ToggleGroup toggleGroup = new PersistentToggleGroup();
    toggleGroup.getToggles().addAll(playToggleButton, pauseToggleButton);
    pauseToggleButton.setSelected(true);
  }

  private void updateBoard() {
    board.updateToNextGeneration();
    repaintGrid();
  }

  private void repaintGrid() {
    int columnCount = board.columnCount();
    int rowCount = board.rowCount();
    HashMap<Position, ArrayList<BoardElement>> elementPositionGrid = new HashMap<>();
    for (int column = 0; column < columnCount; column++)
      for (int row = 0; row < rowCount; row++) {
        if (board.getElementPosition().containsKey(new Position(row, column))
            && !board.getElementPosition().get(new Position(row, column)).isEmpty()) {
          elementPositionGrid.put(new Position(row, column), board.getElementPosition().get(new Position(row, column)));
        } else {
          ArrayList<BoardElement> x = new ArrayList<>();
          x.add(new EmptyElement());
          elementPositionGrid.put(new Position(row, column), x);
        }
      }
    grid.repaint(elementPositionGrid);
    updateGenerationLabel(board.stepNumber());
  }

  private void initializeTimeline() {
    Duration duration = new Duration(Controller.PERIOD_IN_MILLISECONDS);
    EventHandler<ActionEvent> eventHandler = event -> updateBoard();
    KeyFrame keyFrame = new KeyFrame(duration, eventHandler);
    timeline = new Timeline(keyFrame);
    timeline.setCycleCount(Animation.INDEFINITE);
  }

  public void play() {
    timeline.play();
  }

  public void pause() {
    timeline.pause();
  }

  public void pauseToggleButtonAction() {
    this.pause();
  }

  public void playToggleButtonAction() {
    this.play();
  }

  public void restartButtonAction() {
    this.pause();
    board.reset();
    pauseToggleButton.setSelected(true);
    repaintGrid();
  }

  public void initialize(int squareWidth, int squareHeight, int columnCount, int rowCount,
      int initialFireCount,
      int initialFirefighterCount,
      int initialCloudCount,
      int initialMotorizedFireFighterCount,
      int initialMountainCount,
      int initialRoadCount,
      int initialRockeryCount) {

    grid.setDimensions(columnCount, rowCount, squareWidth, squareHeight);

    board = new GameBoard(rowCount, columnCount,
        initialFireCount,
        initialFirefighterCount,
        initialCloudCount,
        initialMotorizedFireFighterCount,
        initialMountainCount,
        initialRoadCount,
        initialRockeryCount);

    board.initializeElements();

    // Initialiser les champs de texte avec les valeurs courantes
    if (fireCountField != null)
      fireCountField.setText(String.valueOf(initialFireCount));
    if (firefighterCountField != null)
      firefighterCountField.setText(String.valueOf(initialFirefighterCount));
    if (cloudCountField != null)
      cloudCountField.setText(String.valueOf(initialCloudCount));
    if (motorCountField != null)
      motorCountField.setText(String.valueOf(initialMotorizedFireFighterCount));
    if (mountainCountField != null)
      mountainCountField.setText(String.valueOf(initialMountainCount));
    if (roadCountField != null)
      roadCountField.setText(String.valueOf(initialRoadCount));
    if (rockeryCountField != null)
      rockeryCountField.setText(String.valueOf(initialRockeryCount));

    repaintGrid();
  }

  public void oneStepButtonAction() {
    this.pause();
    updateBoard();
  }

  private void updateGenerationLabel(int value) {
    generationNumberLabel.setText(Integer.toString(value));
  }
}