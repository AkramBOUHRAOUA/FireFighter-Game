package model.Visitor;

import model.elements.ExtinguishFire.Cloud;
import model.elements.ExtinguishFire.FireFighter;
import model.elements.ExtinguishFire.MotorizedFireFighter;
import model.elements.Flammable.Fire;
import model.elements.Obstacle.Mountain;
import model.elements.Obstacle.Road;
import model.elements.Obstacle.Rockery;

public class CrossableByMountain implements Visitor {
    @Override
    public boolean visit(Fire fire) {
        return false;
    }

    @Override
    public boolean visit(FireFighter fireFighter) {
        return false;
    }

    @Override
    public boolean visit(Cloud cloud) {
        return false;
    }

    @Override
    public boolean visit(MotorizedFireFighter motorizedFireFighter) {
        return false;
    }

    @Override
    public boolean visit(Mountain mountain) {
        return false;
    }

    @Override
    public boolean visit(Road road) {
        return false;
    }

    @Override
    public boolean visit(Rockery rockery) {
        return false;
    }
}
