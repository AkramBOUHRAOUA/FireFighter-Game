package model.service;

import model.economy.Economy;

public class EconomyService {

    private final Economy economy;

    public EconomyService(Economy economy) {
        this.economy = economy;
    }

    public boolean canBuyTower(int cost) {
        return economy.canAfford(cost);
    }

    public void buyTower(int cost) {
        economy.spend(cost);
    }

    // Indispensable pour la récompense des kills ET la vente de tours
    public void addCoins(int amount) {
        economy.addCoins(amount);
    }

    public void rewardEnemyKill(int amount) {
        economy.addCoins(amount);
    }
}