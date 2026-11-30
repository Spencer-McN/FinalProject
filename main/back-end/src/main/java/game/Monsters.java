package game;

import java.awt.Point;
import java.util.List;

//interface for the sea monsters/boss monster
//Composite interface 
public interface Monsters {
    
    //moving any monster
    void move();

    //getting the position of those monsters or monster
    List<Point> getMonsterLocations();
}
