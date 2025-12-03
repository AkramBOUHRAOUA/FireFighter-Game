package model.world;

import model.service.MovementService;
import model.wave.WaveConfig;
import model.entity.enemy.Dragon;
import model.entity.enemy.Goblin;
import model.entity.enemy.Orc;
import util.Position;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GameMap {

    private final int width;
    private final int height;
    private final Path path;
    private final House house;
    private final MovementService movementService;
    private final Set<Position> buildableSlots;

    public GameMap(int width, int height, Path path, House house, MovementService movementService) {
        this.width = width;
        this.height = height;
        this.path = path;
        this.house = house;
        this.movementService = movementService;
        this.buildableSlots = generateBuildableSlots();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Path getPath() {
        return path;
    }

    public House getHouse() {
        return house;
    }

    public MovementService getMovementService() {
        return movementService;
    }

    public Set<Position> getBuildableSlots() {
        return buildableSlots;
    }

    public boolean isOnPath(Position pos) {
        for (Position p : path.getPoints()) {
            if (p.distanceTo(pos) < 0.8)
                return true;
        }
        return false;
    }

    public boolean isBuildable(Position pos) {
        return buildableSlots.contains(pos);
    }

    public boolean isInside(Position pos) {
        return pos.x() >= 0 && pos.x() < width && pos.y() >= 0 && pos.y() < height;
    }

    private Set<Position> generateBuildableSlots() {
        Set<Position> slots = new HashSet<>();
        Random rand = new Random();
        List<Position> pathPoints = path.getPoints();

        // CORRECTION : Pas de 10 (au lieu de 5) -> Moins de slots
        for (int i = 0; i < pathPoints.size(); i += 10) {
            Position p = pathPoints.get(i);
            int cx = (int) p.x();
            int cy = (int) p.y();

            for (int k = 0; k < 2; k++) { // Seulement 2 essais par point
                int dx = rand.nextInt(5) - 2;
                int dy = rand.nextInt(5) - 2;
                Position candidate = new Position(cx + dx, cy + dy);

                if (isInside(candidate) && !isOnPath(candidate) &&
                        candidate.distanceTo(house.getPosition()) > 3.0) {
                    slots.add(candidate);
                }
            }
        }
        return slots;
    }

    public static GameMap sampleMap() {
        int gridWidth = 40;
        int gridHeight = 22;
        List<Position> controlPoints = new ArrayList<>();
        controlPoints.add(new Position(0, 2));
        controlPoints.add(new Position(8, 2));
        controlPoints.add(new Position(8, 15));
        controlPoints.add(new Position(16, 15));
        controlPoints.add(new Position(16, 4));
        controlPoints.add(new Position(26, 4));
        controlPoints.add(new Position(26, 18));
        controlPoints.add(new Position(36, 18));
        controlPoints.add(new Position(36, 10));

        Path path = new Path(controlPoints);
        House house = new House(new Position(36, 10), 200);

        return new GameMap(gridWidth, gridHeight, path, house, new MovementService());
    }

    // ... Imports inchangés ...
    // Le début de la classe (champs, constructeur, generateBuildableSlots) reste
    // inchangé
    // ...

    // --- SEULE CETTE MÉTHODE CHANGE ---
    public static List<WaveConfig> sampleWaves() {
        List<WaveConfig> waves = new ArrayList<>();

        // Génération automatique de 10 vagues
        for (int i = 1; i <= 10; i++) {
            List<Class<? extends model.entity.enemy.Enemy>> enemies = new ArrayList<>();

            // Plus la vague est haute, plus il y a d'ennemis
            int count = 3 + i * 2; // Vague 1=5 ennemis, Vague 2=7, etc.
            double interval = Math.max(0.5, 2.0 - (i * 0.1)); // De plus en plus rapide

            for (int j = 0; j < count; j++) {
                // Mélange des types selon la difficulté
                if (i < 3) {
                    enemies.add(Goblin.class); // Vagues 1-2 : Que des Gobelins
                } else if (i < 6) {
                    // Vagues 3-5 : Gobelins + Orcs (1 chance sur 3)
                    if (Math.random() > 0.7)
                        enemies.add(Orc.class);
                    else
                        enemies.add(Goblin.class);
                } else {
                    // Vagues 6+ : Gobelins, Orcs et Dragons
                    double r = Math.random();
                    if (r > 0.8)
                        enemies.add(Dragon.class);
                    else if (r > 0.5)
                        enemies.add(Orc.class);
                    else
                        enemies.add(Goblin.class);
                }
            }

            waves.add(new WaveConfig(enemies, interval));
        }

        return waves;
    }
}