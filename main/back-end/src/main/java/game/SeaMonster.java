package game;

import java.util.Observer;
import java.util.Observable;    
import java.util.Random;
import java.awt.Point;
import java.util.List;
import java.util.ArrayList;

//Leaf concrete class for the composite design
//the sea monsters that follow the boss monster 
public class SeaMonster implements Monsters, Observer {

    Point monsterPosition;
    OceanMap map;
    Random rand = new Random();
    MoveStrategy moveStrategy;
    Ship ship;

    //constructor to set starting position on map for the monster
    public SeaMonster(Point startingPosition, OceanMap passedMap, MoveStrategy passedMoveStrategy, Ship passedShip) {
        monsterPosition = startingPosition;
        map = passedMap;
        moveStrategy = passedMoveStrategy;
        ship = passedShip;
    }

    //move the monster with its strategy for movement
    //called by bossmonster
    @Override
    public void move() {
        monsterPosition = moveStrategy.moveUnit(monsterPosition, ship.getShipLocation(), map);
    }

    //return this monsters location
    @Override
    public List<Point> getMonsterLocations() {
        return List.of(monsterPosition);
    }

    //set the strategy for how it moves
    public void setMoveStrategy(MoveStrategy newMoveStrategy) {
        moveStrategy = newMoveStrategy;
    }

    //get the strategy for this monster moves
    public MoveStrategy getMoveStrategy() {
        return moveStrategy;
    }

    //possible update that can be used if individual monsters are added as observers
    //currently just boss does now
    public void update(Observable o, Object arg) {
        //check if instance 
        if (o instanceof Ship) {
            //cast
            ship = (Ship) o;
            //whenever the ship updates, move the sea monster
            move();
        }
    }


}
