package game;

import java.awt.Point;
import java.util.List;
import java.util.Observer;

import game.Ship;
import game.Monsters;
import game.StraightStrategy;

import java.util.ArrayList;

//Both the singleton monster and composition node for the composite pattern of monsters
//as well as observer for ships movements.
//the boss monster that user can be killed by and has other
//monsters following it around the map so when dies, all other monsters in hive mind die
public class BossMonster implements Monsters, Observer{
    
    //static instace of this class for singleton
    private static BossMonster instance = null;

    //position of boss
    Point position;
    //need map to know where things are
    OceanMap map;
    //strategy for the monsters movement
    MoveStrategy moveStrategy;
    //the users ship to follow
    Ship ship;
    //the monsters that follow and depend on boss composite object
    List<SeaMonster> subMonsters;

    //constructor
    //private because a singleton, needs getInstance method to access it
    private BossMonster(Point passedPosition, MoveStrategy newMoveStrategy) {
        position = passedPosition;
        subMonsters = new ArrayList<>();
        moveStrategy = newMoveStrategy;
    }

    //get instance method 
    //static to call before boss is created
    //every game calls it and resets the boss, but its still the same one
    public static BossMonster getInstance(Point passedPosition, OceanMap passedMap) {
        //if null, then can make single instance
        if (instance == null) {
            instance = new BossMonster(passedPosition, new StraightStrategy());

        }
        //each call then resets the boss's position and sub monsters
        instance.map = passedMap;
        instance.position = passedPosition;
        instance.subMonsters.clear();
    
        //if not, already exists so just return the instance already created
        return instance;
    }

    //put the sea monstrer in the boss's group of sub monsters as leaf objects
    //the factory does this
    public void addMonster(SeaMonster seaMonster) {
        subMonsters.add(seaMonster);
    }

    //take a monster from the boss's group of sub monsters
    public void removeMonster(SeaMonster seaMonster) {
        subMonsters.remove(seaMonster);
    }

    //set strategy for movement of boss monster
    public void setMoveStrategy(MoveStrategy newMoveStrategy) {
        moveStrategy = newMoveStrategy;
    }

    //getter for strategy
    public MoveStrategy getMoveStrategy() {
        return moveStrategy;
    }

    //getter for list of sea monsters
    public List<SeaMonster> getSubMonsters() {
        return subMonsters;
    }

    //move method to control how it and all sub monsters move
    @Override
    public void move() {
        //move the boss monster with strategy method
        position = moveStrategy.moveUnit(position, ship.getShipLocation(), map);

        //move all submonsters by just calling their move
        for (SeaMonster subMonster : subMonsters) {
            subMonster.move();
        }
    }

    //get the location of boss and all its sub monsters
    @Override
    public List<Point> getMonsterLocations() {

        //make new list and store all the positions of the boss and monsters
        List<Point> locations = new ArrayList<>();
        locations.add(position);

        //add all the sub monsters locations
        for (SeaMonster subMonster : subMonsters) {
            locations.addAll(subMonster.getMonsterLocations());
        }

        //return the list of locations
        return locations;
    }
    
    //update method from observer pattern
    @Override
    public void update(java.util.Observable o, Object arg) {

        //checking if observable ship class
        if (o instanceof Ship) {
            //but if ship moved, then call move for boss and sub monsters methd
            ship = (Ship) o;
            move();
        }
    }

    //just return the boss's position only
    public Point getBossPosition() {
        return position;
    }

    //method to handle when monster is hit with cannonball
    //will sink them if hit
    public boolean sinkMonster(Point sunkPoint){
        //check all monsters locations to see if any match the point
        for (SeaMonster m : subMonsters) {
            if (m.getMonsterLocations().contains(sunkPoint)) {
                //if matches, remove it from list of monsters
                subMonsters.remove(m);
                //return right away saying it was sunk
                return true;
            }
        }
        //no match, return false, nothing sunk
        return false;
    }
}