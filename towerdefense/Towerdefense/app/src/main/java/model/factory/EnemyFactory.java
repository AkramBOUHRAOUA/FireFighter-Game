package model.factory;

import model.entity.enemy.*;

public class EnemyFactory {

    public static Enemy createEnemy(Class<? extends Enemy> type) {
        // Ici, on remplace la réflexion par une instanciation explicite.
        if (type.equals(Goblin.class))
            return new Goblin();
        if (type.equals(Orc.class))
            return new Orc();
        if (type.equals(Dragon.class))
            return new Dragon();

        throw new IllegalArgumentException("Type d'ennemi inconnu : " + type.getSimpleName());
    }
}