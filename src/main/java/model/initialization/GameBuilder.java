package model.initialization;

import model.elements.BoardElement;
import model.elements.ExtinguishFire.Cloud;
import model.elements.ExtinguishFire.FireFighter;
import model.elements.ExtinguishFire.MotorizedFireFighter;
import model.elements.Flammable.Fire;
import model.elements.Obstacle.Mountain;
import model.elements.Obstacle.Road;
import model.elements.Obstacle.Rockery;
import model.services.FireExtinguishService;
import model.services.FirePathFinder;
import model.services.FireSpreadService;
import model.services.MovementService;
import model.world.World;

import java.util.ArrayList;
import java.util.HashMap;
import util.Position;
import model.Builder.IGameBuilder;

/**
 * Implémentation du pattern Builder.
 * Construit un monde complet (clouds, feux, pompiers, routes, montagnes…).
 * Injection des services utilisés par plusieurs entités (Movement,
 * PathFinder…).
 */
public class GameBuilder implements IGameBuilder {

    // Quantités des différents éléments
    int firefighters = 0;
    int fires = 0;
    int clouds = 0;
    int motorizedFireFighters = 0;
    int roads = 0;
    int mountains = 0;
    int rockerys = 0;

    // Services réutilisés par les entités créées
    MovementService movement = new MovementService();
    FirePathFinder pathFinder = new FirePathFinder();
    FireSpreadService spreadService = new FireSpreadService(movement);
    FireExtinguishService extinguishService = new FireExtinguishService(movement);

    // Référence vers le monde et sa map d’éléments
    private final HashMap<Position, ArrayList<BoardElement>> elementPosition;
    private final World world;

    public GameBuilder(World world, HashMap<Position, ArrayList<BoardElement>> elementPosition) {
        this.elementPosition = elementPosition;
        this.world = world;
    }

    // Chaque méthode stocke la quantité voulue puis renvoie this (builder fluide)
    @Override
    public IGameBuilder setFire(int fires) {
        this.fires = fires;
        return this;
    }

    @Override
    public IGameBuilder setFireFighter(int fireFighters) {
        this.firefighters = fireFighters;
        return this;
    }

    @Override
    public IGameBuilder setCloud(int clouds) {
        this.clouds = clouds;
        return this;
    }

    @Override
    public IGameBuilder setMotorizedFireFighter(int motorizedFireFighters) {
        this.motorizedFireFighters = motorizedFireFighters;
        return this;
    }

    @Override
    public IGameBuilder setMountain(int mountains) {
        this.mountains = mountains;
        return this;
    }

    public IGameBuilder setRoad(int roads) {
        this.roads = roads;
        return this;
    }

    public IGameBuilder setRockery(int rockerys) {
        this.rockerys = rockerys;
        return this;
    }

    /**
     * Construit réellement la carte.
     * Chaque élément est instancié puis placé via son initialize().
     */
    @Override
    public void build() {

        for (int i = 0; i < clouds; i++)
            new Cloud().initialize(world, elementPosition);

        for (int i = 0; i < roads; i++)
            new Road().initialize(world, elementPosition);

        for (int i = 0; i < rockerys; i++)
            new Rockery().initialize(world, elementPosition);

        for (int i = 0; i < fires; i++)
            new Fire(movement, spreadService).initialize(world, elementPosition);

        for (int i = 0; i < motorizedFireFighters; i++)
            new MotorizedFireFighter(pathFinder, extinguishService).initialize(world, elementPosition);

        for (int i = 0; i < firefighters; i++)
            new FireFighter(pathFinder, extinguishService).initialize(world, elementPosition);

        for (int i = 0; i < mountains; i++)
            new Mountain().initialize(world, elementPosition);
    }
}
