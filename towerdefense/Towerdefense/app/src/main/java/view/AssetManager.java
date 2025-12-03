package view;

import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;

public class AssetManager {

    private static AssetManager instance;
    private final Map<String, Image> images = new HashMap<>();

    private AssetManager() {
        // --- CHARGEMENT DES TILES (Sol & Tours) ---
        load("grass", "/view/assets/tiles/grass.png");
        load("path", "/view/assets/tiles/path.png"); // ou path_horizontal.png selon ton choix
        load("slot", "/view/assets/tiles/slot.png");
        load("buildable", "/view/assets/tiles/buildable.png");
        load("house", "/view/assets/tiles/house.png");

        load("archer_tower", "/view/assets/tiles/archer_tower.png");
        load("barbarian_tower", "/view/assets/tiles/barbarian_tower.png");
        load("mage_tower", "/view/assets/tiles/mage_tower.png");

        // --- CHARGEMENT DES UNITÉS (Animations) ---
        // Gobelin
        load("goblin_up_1", "/view/assets/tiles/units/goblin_walk_up1.png");
        load("goblin_up_2", "/view/assets/tiles/units/goblin_walk_up2.png");
        load("goblin_down_1", "/view/assets/tiles/units/goblin_walk_down1.png");
        load("goblin_down_2", "/view/assets/tiles/units/goblin_walk_down2.png");
        load("goblin_right_1", "/view/assets/tiles/units/goblin_walk_right1.png");
        load("goblin_right_2", "/view/assets/tiles/units/goblin_walk_right2.png");

        // Orc
        load("orc_up_1", "/view/assets/tiles/units/orc_walk_up1.png");
        load("orc_up_2", "/view/assets/tiles/units/orc_walk_up2.png");
        load("orc_down_1", "/view/assets/tiles/units/orc_walk_down1.png");
        load("orc_down_2", "/view/assets/tiles/units/orc_walk_down2.png");
        load("orc_right_1", "/view/assets/tiles/units/orc_walk_right1.png");
        load("orc_right_2", "/view/assets/tiles/units/orc_walk_right2.png");

        // Dragon
        load("dragon_up_1", "/view/assets/tiles/units/dragon_walk_up1.png");
        load("dragon_up_2", "/view/assets/tiles/units/dragon_walk_up2.png");
        load("dragon_down_1", "/view/assets/tiles/units/dragon_walk_down1.png");
        load("dragon_down_2", "/view/assets/tiles/units/dragon_walk_down2.png");
        load("dragon_right_1", "/view/assets/tiles/units/dragon_walk_right1.png");
        load("dragon_right_2", "/view/assets/tiles/units/dragon_walk_right2.png");

        // Barbare (Allié)
        load("barbarian_unit", "/view/assets/tiles/units/barbarian.png");
    }

    public static AssetManager getInstance() {
        if (instance == null) {
            instance = new AssetManager();
        }
        return instance;
    }

    private void load(String name, String path) {
        try {
            var url = getClass().getResource(path);
            if (url != null) {
                images.put(name, new Image(url.toExternalForm()));
            } else {
                System.err.println("⚠ Image introuvable : " + path);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de : " + path);
            e.printStackTrace();
        }
    }

    public Image get(String name) {
        return images.get(name);
    }
}