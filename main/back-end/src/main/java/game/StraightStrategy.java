package game;

import java.awt.Point;
import java.util.Random;

//another concrete movement strategy that just moves units in straight lines
public class StraightStrategy implements MoveStrategy {

    Random rand = new Random();
    //for deciding whether to move in x or y, get 1 or 2 randomly
    int randomChoice = rand.nextInt(2) + 1;

    //constructor 
    public StraightStrategy() {

    }

    //move method for moving straight in one direction
    @Override
    public Point moveUnit(Point position, Point shipLocation, OceanMap map) {
			
        //if random number 1, then try moving in x first
        //immedialy move after one change in x or y
        if(randomChoice == 1)
        {
            //move in x direction first if available
            if(shipLocation.x < position.x && map.checkBlocked(position.x - 1, position.y) == false)
            {
                position.x = position.x - 1;
                return position;
            }
            
            if(shipLocation.x > position.x && map.checkBlocked(position.x + 1, position.y) == false)
            {
                position.x = position.x + 1;
                return position;
            }

             //move in y direction
            if(shipLocation.y < position.y && map.checkBlocked(position.x, position.y - 1) == false)
            {
                position.y = position.y - 1;
                return position;
            }
            
            if(shipLocation.y > position.y && map.checkBlocked(position.x, position.y + 1) == false)
            {
                position.y = position.y + 1;
                return position;
            }
        }
        else
        {
            //move in y direction first if available
            if(shipLocation.y < position.y && map.checkBlocked(position.x, position.y - 1) == false)
            {
                position.y = position.y - 1;
                return position;
            }
            
            if(shipLocation.y > position.y && map.checkBlocked(position.x, position.y + 1) == false)
            {
                position.y = position.y + 1;
                return position;
            }

            //then x
            if(shipLocation.x < position.x && map.checkBlocked(position.x - 1, position.y) == false)
            {
                position.x = position.x - 1;
                return position;
            }
            
            if(shipLocation.x > position.x && map.checkBlocked(position.x + 1, position.y) == false)
            {
                position.x = position.x + 1;
                return position;
            }
        }			

            
        return position;
    }

    //return the name of strategy for picture for pirates drawn
    @Override
    public String getName() {
        return "straight";
    }
}