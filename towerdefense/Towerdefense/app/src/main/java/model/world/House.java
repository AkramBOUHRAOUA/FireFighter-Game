package model.world;

import util.Position;

/**
 * La maison à protéger.
 */
public class House {

    private final Position position;
    private final int maxHealth;
    private int health;

    public House(Position position) {
        this(position, 200);
    }

    public House(Position position, int maxHealth) {
        this.position = position;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    public Position getPosition() {
        return position;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

    public boolean isDestroyed() {
        return health <= 0;
    }
}
