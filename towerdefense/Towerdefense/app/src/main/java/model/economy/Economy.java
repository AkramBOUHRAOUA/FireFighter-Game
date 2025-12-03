package model.economy;

public class Economy {

    private int coins;

    public Economy(int startingCoins) {
        this.coins = startingCoins;
    }

    public int getCoins() {
        return coins;
    }

    public boolean canAfford(int amount) {
        return coins >= amount;
    }

    public void addCoins(int amount) {
        if (amount > 0) {
            coins += amount;
        }
    }

    public void spend(int amount) {
        if (canAfford(amount)) {
            coins -= amount;
        }
    }
}
