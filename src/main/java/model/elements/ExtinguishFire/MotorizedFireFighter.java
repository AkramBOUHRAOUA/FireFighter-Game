package model.elements.ExtinguishFire;

import javafx.scene.image.Image;
import model.Visitor.Visitor;
import model.elements.BoardElement;
import model.services.FireExtinguishService;
import model.services.FirePathFinder;
import model.services.MovementService;
import model.world.World;
import util.Position;

import java.util.*;

public class MotorizedFireFighter extends FireFighters {

    private static final Image IMAGE = new Image("/view/images/motorized_firefighter.png");

    // Services de stratégie
    private final FirePathFinder pathFinder;
    private final FireExtinguishService extinguishService;

    public MotorizedFireFighter(FirePathFinder pathFinder,
            FireExtinguishService extinguishService) {
        this.pathFinder = pathFinder;
        this.extinguishService = extinguishService;
    }

    public MotorizedFireFighter() {
        MovementService mvt = new MovementService();
        this.pathFinder = new FirePathFinder();
        this.extinguishService = new FireExtinguishService(mvt);
    }

    @Override
    public Image getImage() {
        return IMAGE;
    }

    @Override
    public Boolean accept(Visitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public void update(World world, Position pos,
            HashMap<Position, ArrayList<BoardElement>> newMap,
            ArrayList<Position> ext) {

        var map = world.getElementPosition();
        List<Position> newPositions = new ArrayList<>();

        // Premier déplacement
        Position first = pathFinder.neighborClosestToFire(world, pos);
        newPositions.add(first);

        // Deuxième déplacement
        Position second = pathFinder.neighborClosestToFire(world, first);

        // S'il peut faire deux pas
        if (canMove(second, map, newMap)) {
            newPositions.add(second);
            extinguishService.moveTwoAndExtinguish(world, newPositions, this, map, newMap, ext);
        } else {
            // Sinon, il tente un seul déplacement valide
            for (Position neigh : world.neighbors(pos)) {
                if (canMove(neigh, map, newMap)) {
                    newPositions.add(neigh);
                    extinguishService.moveOneAndExtinguish(world, neigh, this, map, newMap, ext);
                    break;
                }
            }
        }
    }
}
