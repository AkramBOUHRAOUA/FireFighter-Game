package model.initialization;

import model.Builder.IGameBuilder;

public class Director {
    IGameBuilder gameBuilder;
    public Director(IGameBuilder gameBuilder){
        this.gameBuilder=gameBuilder;
    }
    public void constructGame(int initialFireCount,int initialFirefighterCount,int initialCloudCount,int initialMotorizedFireFighterCount,
                              int initialMountainCount ,int initialRoadCount,int initialRockeryCount) {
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
