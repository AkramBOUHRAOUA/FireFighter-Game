package model.initialization;

import model.Builder.IGameBuilder;

/**
 * Director du pattern Builder.
 * Configure le GameBuilder avec les bonnes quantités d’éléments.
 * Ne crée aucun objet lui-même : délègue à GameBuilder.
 */
public class Director {

    IGameBuilder gameBuilder;

    public Director(IGameBuilder gameBuilder) {
        this.gameBuilder = gameBuilder;
    }

    /**
     * Configure la construction d’un monde.
     * Chaîne les appels de configuration puis déclenche build().
     */
    public void constructGame(int initialFireCount,
            int initialFirefighterCount,
            int initialCloudCount,
            int initialMotorizedFireFighterCount,
            int initialMountainCount,
            int initialRoadCount,
            int initialRockeryCount) {

        this.gameBuilder.setFire(initialFireCount)
                .setFireFighter(initialFirefighterCount)
                .setRoad(initialRoadCount)
                .setCloud(initialCloudCount)
                .setMotorizedFireFighter(initialMotorizedFireFighterCount)
                .setMountain(initialMountainCount)
                .setRockery(initialRockeryCount)
                .build();
    }
}
