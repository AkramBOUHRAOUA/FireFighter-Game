package model.Visitor;

import model.elements.ExtinguishFire.Cloud;
import model.elements.ExtinguishFire.FireFighter;
import model.elements.ExtinguishFire.MotorizedFireFighter;
import model.elements.Flammable.Fire;
import model.elements.Obstacle.Mountain;
import model.elements.Obstacle.Road;
import model.elements.Obstacle.Rockery;

public interface Visitor {
    boolean visit(Fire fire);

    boolean visit(FireFighter fireFighter);

    boolean visit(Cloud cloud);

    boolean visit(MotorizedFireFighter motorizedFireFighter);

    boolean visit(Mountain mountain);

    boolean visit(Road road);

    boolean visit(Rockery rockery);
}
