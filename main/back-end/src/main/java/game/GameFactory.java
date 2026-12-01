package game;

import java.awt.Point;
import java.util.List;

import game.BossMonster;
import game.PirateShip;

//abstract factory design pattern to control making the various elements of the game
public abstract class GameFactory {

    OceanMap map;
    Ship ship;
    Point treasure;
    Point startPlayer;

    //monster and pirates start this far away from users ship
    static final int SAFE_MAP = 7;

    //constructor to make the factory
    public GameFactory(OceanMap newMap, Ship newShip, Point newTreasure) {
        map = newMap;
        ship = newShip;
        treasure = newTreasure;
        //players starting location
        startPlayer = new Point(ship.getShipLocation().x, ship.getShipLocation().y);

    }

    //abstract method to create the various elements
    public abstract List<PirateShip> createPirateShips();
    public abstract List<SeaMonster> createMonsters();
    public abstract BossMonster createBossMonster();
    public abstract String getName();


    //method to get a random open spot on the map that is safe distance constant away
    public Point rndOpenSpotSafe() {
        return map.rndOpenSpot(startPlayer, SAFE_MAP + 1);
    }

    //way of abstracting which game factory is chosen
    //they are only mentioned here 
    public static GameFactory getFactory(String difficulty, OceanMap map, Ship ship, Point treasure) {
        if(difficulty != null && difficulty.equalsIgnoreCase("hard")) {
            return new HardGameFactory(map, ship, treasure);
        }

        //if 'hard' not specified, then make default normal game factory
        return new NormalGameFactory(map, ship, treasure);
    }
}
