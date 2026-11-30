package game;

import java.util.Random;
import java.awt.Point;

public class RangeStrategy implements MoveStrategy {
    
    Random rndValue = new Random();
    int range = 5;
  
    boolean following = false;

    //its strategy for when it starts chasing ship
    StraightStrategy straightStrategy = new StraightStrategy();

    //empty constructor
    public RangeStrategy() {
    }

    //move method
    public Point moveUnit(Point position, Point shipLocation, OceanMap map) {

        //check distance from the ship
        int distance = Math.abs(shipLocation.x - position.x) + Math.abs(shipLocation.y - position.y);

        //if within range, then chase
        if(distance <= range) 
        {
            following = true;
        }

        //if following, then normal strategy movemnt
        if(following) {
            return straightStrategy.moveUnit(position, shipLocation, map);

        }

        //if not following, then return same stationary position
       return position;

    }

    public String getName() {
        return "range";
    }

}
