package game;

import java.awt.Point;
import java.util.Random;

//Strategy for the moving strategy pattern 
//moves unit in diagonal directions only when chasing the ship
public class DiagonalStrategy implements MoveStrategy {

    //constructor
    public DiagonalStrategy() {
        
    }
  
    //move method for actually moving the unit diagonal 
    @Override
    public Point moveUnit(Point position, Point shipLocation, OceanMap map) {
        
        //determines the ships location with x and y in relation to the unit chasing
        //if ship is located diagonally, the x and y move in their direction to move diagonal


        //Ship is left and up and space to move to is free
        if(shipLocation.x < position.x && shipLocation.y < position.y && map.checkBlocked(position.x - 1, position.y-1) == false)
        {
            position.x = position.x - 1;
            position.y = position.y - 1;
            return position;
        }
        
        //ship is down and right and space is free to move to
        if(shipLocation.x > position.x && shipLocation.y > position.y && map.checkBlocked(position.x + 1, position.y+1) == false)
        {
            position.x = position.x + 1;
            position.y = position.y + 1;
            return position;
        }

        //ship is down and left and space is free to move to
        if(shipLocation.x < position.x && shipLocation.y > position.y && map.checkBlocked(position.x - 1, position.y+1) == false)
        {
            position.x = position.x - 1;
            position.y = position.y + 1;
            return position;
        }
        
        //ship is up and to the right and space is free to move to
        if(shipLocation.x > position.x && shipLocation.y < position.y && map.checkBlocked(position.x + 1, position.y-1) == false)
        {
            position.x = position.x + 1;
            position.y = position.y - 1;
            return position;
        }

        //return the units new position, whether changed or stayed the same
        return position;
    }

    //get name of the strategy to use the right picture for the unit
    @Override
    public String getName() {
        return "diagonal";
    }
    
}
