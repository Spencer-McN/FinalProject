package game;

import java.awt.Point;

//interface for stategy design pattern
//the movement strategies
public interface MoveStrategy {

    //the move method that will be overriden by the different move strategies
    //position of pirate ship/monster, users ship, and map to know islands 
    //return the new position or same if doesn't move
    Point moveUnit(Point position, Point shipLocation, OceanMap map);

    //get string name for the type of movement strategy to draw certain images
    String getName();
}
