package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import model.GameState;
import model.entity.enemy.BaseEnemy;
import model.entity.enemy.Dragon;
import model.entity.enemy.Enemy;
import model.entity.enemy.Orc;
import model.entity.projectile.Projectile;
import model.entity.tower.*;
import model.world.GameMap;
import model.world.House;
import util.Position;

import java.util.List;

public class GameCanvas extends Canvas {

    private double scaleFactor = 1.0;
    private final double tileSize = 48.0;
    private Position hoverCell;

    // Timer pour l'animation (alternance des pas)
    private double animationTime = 0;

    public GameCanvas(double width, double height) {
        super(width, height);
        // Force le chargement des assets
        AssetManager.getInstance();
    }

    public void setHoverCell(Position p) {
        this.hoverCell = p;
    }

    public double getTileSize() {
        return tileSize;
    }

    public void setScaleFactor(double s) {
        this.scaleFactor = s;
    }

    public Position screenToWorld(double sx, double sy) {
        return new Position((int) (sx / (tileSize * scaleFactor)), (int) (sy / (tileSize * scaleFactor)));
    }

    public void render(GameState state) {
        // Vitesse de l'animation : change d'image toutes les ~10-15 frames
        animationTime += 0.05;

        GraphicsContext g = getGraphicsContext2D();

        // 1. DESSINER LE FOND (Herbe partout)
        Image grass = AssetManager.getInstance().get("grass");
        if (grass != null) {
            for (int x = 0; x < state.getMap().getWidth(); x++) {
                for (int y = 0; y < state.getMap().getHeight(); y++) {
                    g.drawImage(grass, x * tileSize * scaleFactor, y * tileSize * scaleFactor, tileSize * scaleFactor,
                            tileSize * scaleFactor);
                }
            }
        } else {
            g.setFill(Color.FORESTGREEN);
            g.fillRect(0, 0, getWidth(), getHeight());
        }

        GameMap map = state.getMap();

        drawBuildableSlots(g, map);
        drawPath(g, map);
        drawHouse(g, state.getHouse());
        drawTowers(g, state.getTowers());
        drawEnemies(g, state.getEnemies());
        drawProjectiles(g, state.getProjectiles());

        // Curseur
        if (hoverCell != null) {
            double x = hoverCell.x() * tileSize * scaleFactor;
            double y = hoverCell.y() * tileSize * scaleFactor;
            g.setLineWidth(2);
            g.setStroke(map.isBuildable(hoverCell) ? Color.LIME : Color.WHITE);
            g.strokeRect(x, y, tileSize * scaleFactor, tileSize * scaleFactor);
        }
    }

    // ... Imports habituels ...
    // Garde le début de la classe (Attributs, Constructeur, Render...)

    // --- DESSIN DES ENNEMIS ANIMÉS ---
    private void drawEnemies(GraphicsContext g, List<Enemy> enemies) {
        for (Enemy enemy : enemies) {
            double x = enemy.getPosition().x() * tileSize * scaleFactor;
            double y = enemy.getPosition().y() * tileSize * scaleFactor;
            double size = tileSize * scaleFactor;

            String typePrefix = "goblin";
            if (enemy instanceof Orc)
                typePrefix = "orc";
            else if (enemy instanceof Dragon)
                typePrefix = "dragon";

            // 1. Récupérer la direction depuis le modèle (calculé par MovementService)
            String dir = "right"; // defaut
            if (enemy instanceof BaseEnemy) {
                dir = ((BaseEnemy) enemy).getDirection();
            }

            // Note: Si tu n'as pas d'images "_left", on utilise "right"
            // Si tu n'as pas "_up", on utilise "down"
            if (dir.equals("left"))
                dir = "right"; // On pourrait faire un flip horizontal ici
            // 2. Animation (Frame 1 ou 2)
            int frame = ((int) animationTime % 2) + 1;

            // Clé finale : ex "goblin_down_1"
            String key = typePrefix + "_" + dir + "_" + frame;

            Image sprite = AssetManager.getInstance().get(key);

            if (sprite != null) {
                // Pour les gros ennemis (Orc/Dragon), on dessine un peu plus grand mais centré
                double drawSize = size;
                double offset = 0;

                if (enemy instanceof Dragon || enemy instanceof Orc) {
                    drawSize = size * 1.5; // Plus grand visuellement
                    offset = (drawSize - size) / 2; // Pour centrer
                }

                g.drawImage(sprite, x - offset, y - offset, drawSize, drawSize);
            } else {
                // Fallback
                g.setFill(Color.RED);
                g.fillOval(x, y, size, size);
            }

            // 3. BARRE DE VIE CORRIGÉE
            // On utilise une largeur fixe (ex: 40px) au lieu de dépendre de la taille de
            // l'ennemi
            double barWidth = tileSize * scaleFactor * 0.8;
            double barX = x + (size - barWidth) / 2; // Centré horizontalement

            g.setFill(Color.RED);
            g.fillRect(barX, y - 8, barWidth, 5);

            g.setFill(Color.LIME);
            // PV max arbitraires pour l'affichage (à améliorer avec une méthode
            // getMaxHealth())
            double maxHp = 30.0;
            if (enemy instanceof Orc)
                maxHp = 80.0;
            if (enemy instanceof Dragon)
                maxHp = 150.0;

            double hpRatio = Math.max(0, enemy.getHealth() / maxHp);
            g.fillRect(barX, y - 8, barWidth * hpRatio, 5);

            // Petit contour noir pour la barre
            g.setStroke(Color.BLACK);
            g.setLineWidth(1);
            g.strokeRect(barX, y - 8, barWidth, 5);
        }
    }

    // ... Le reste (drawTowers, drawProjectiles...) reste inchangé ...
    private void drawTowers(GraphicsContext g, List<Tower> towers) {
        for (Tower t : towers) {
            double x = t.getPosition().x() * tileSize * scaleFactor;
            double y = t.getPosition().y() * tileSize * scaleFactor;
            double size = tileSize * scaleFactor;

            Image img = null;
            if (t instanceof ArcherTower)
                img = AssetManager.getInstance().get("archer_tower");
            else if (t instanceof MageTower)
                img = AssetManager.getInstance().get("mage_tower");
            else if (t instanceof BarbarianTower)
                img = AssetManager.getInstance().get("barbarian_tower");

            if (img != null) {
                g.drawImage(img, x, y, size, size);
            } else {
                g.setFill(Color.GRAY);
                g.fillRect(x + 4, y + 4, size - 8, size - 8);
            }

            // Unités barbares (soldats alliés)
            if (t instanceof BarbarianTower) {
                Image barbUnitImg = AssetManager.getInstance().get("barbarian_unit");
                for (BarbarianUnit u : ((BarbarianTower) t).getUnits()) {
                    double ux = u.getPosition().x() * tileSize * scaleFactor;
                    double uy = u.getPosition().y() * tileSize * scaleFactor;

                    if (barbUnitImg != null) {
                        // Dessine le petit soldat (taille réduite, ex: 24px)
                        g.drawImage(barbUnitImg, ux + 12, uy + 12, size / 2, size / 2);
                    } else {
                        g.setFill(Color.CYAN);
                        g.fillRect(ux + 16, uy + 16, 12, 12);
                    }
                }
            }
        }
    }

    private void drawBuildableSlots(GraphicsContext g, GameMap map) {
        Image slotImg = AssetManager.getInstance().get("slot");
        // Si pas d'image slot, on dessine un carré semi-transparent
        for (Position p : map.getBuildableSlots()) {
            double x = p.x() * tileSize * scaleFactor;
            double y = p.y() * tileSize * scaleFactor;

            if (slotImg != null) {
                g.drawImage(slotImg, x, y, tileSize * scaleFactor, tileSize * scaleFactor);
            } else {
                g.setFill(Color.rgb(255, 255, 255, 0.2));
                g.fillRect(x + 4, y + 4, tileSize * scaleFactor - 8, tileSize * scaleFactor - 8);
                g.setStroke(Color.WHITE);
                g.setLineWidth(1);
                g.strokeRect(x + 4, y + 4, tileSize * scaleFactor - 8, tileSize * scaleFactor - 8);
            }
        }
    }

    private void drawPath(GraphicsContext g, GameMap map) {
        var points = map.getPath().getPoints();
        if (points.size() < 2)
            return;

        Image pathImg = AssetManager.getInstance().get("path");

        // Si on a une image de chemin, on la dessine sur chaque point du chemin
        if (pathImg != null) {
            for (Position p : points) {
                // On dessine l'image centrée sur la case
                // Attention: le path contient beaucoup de points interpolés.
                // Pour éviter de surcharger, on peut dessiner seulement tous les N points
                // ou dessiner un "trait" texturé.
                // Ici, on dessine simplement sur les cases "entières" proches du chemin
                // (Approximation visuelle)
                g.drawImage(pathImg, p.x() * tileSize * scaleFactor, p.y() * tileSize * scaleFactor,
                        tileSize * scaleFactor, tileSize * scaleFactor);
            }
        } else {
            // Fallback trait
            g.setStroke(Color.SANDYBROWN);
            g.setLineWidth(10 * scaleFactor);
            for (int i = 0; i < points.size() - 1; i++) {
                Position p1 = points.get(i);
                Position p2 = points.get(i + 1);
                g.strokeLine(p1.x() * tileSize * scaleFactor + tileSize / 2,
                        p1.y() * tileSize * scaleFactor + tileSize / 2,
                        p2.x() * tileSize * scaleFactor + tileSize / 2, p2.y() * tileSize * scaleFactor + tileSize / 2);
            }
        }
    }

    private void drawHouse(GraphicsContext g, House house) {
        double x = house.getPosition().x() * tileSize * scaleFactor;
        double y = house.getPosition().y() * tileSize * scaleFactor;
        Image hImg = AssetManager.getInstance().get("house");
        if (hImg != null) {
            g.drawImage(hImg, x, y, tileSize * scaleFactor, tileSize * scaleFactor);
        } else {
            g.setFill(Color.BLUE);
            g.fillRect(x, y, tileSize * scaleFactor, tileSize * scaleFactor);
        }
    }

    private void drawProjectiles(GraphicsContext g, List<Projectile> projectiles) {
        g.setFill(Color.YELLOW);
        for (Projectile p : projectiles) {
            double x = p.getPosition().x() * tileSize * scaleFactor + tileSize / 2 - 4;
            double y = p.getPosition().y() * tileSize * scaleFactor + tileSize / 2 - 4;
            g.fillOval(x, y, 8, 8);
        }
    }
}