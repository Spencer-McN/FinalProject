package game;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import java.awt.Point;
import org.junit.jupiter.api.Test;



public class StraightStrategyTest {
    
    OceanMap map;
    StraightStrategy strategy;

    //set up stuff for methods
    @BeforeEach
    public void setUp() {
        map = new OceanMap();
        map.islands = new boolean[OceanMap.SIZE][OceanMap.SIZE];
        strategy = new StraightStrategy();
    }


    //test if the movement works
    @Test
    public void testMovement() {

        //pick choice for random movement so can be tested
        strategy.randomChoice = 1;
        //starting point for pirate
        Point pirate = new Point(10, 10);

        //move toward ship at 15,15 to change the pirate point
        strategy.moveUnit(pirate, new Point(11, 10), map);

        //it should have moved one square right
        assertEquals(new Point(11,10), pirate);

    }

    @Test
    public void testCanGetAroundIsland()
    {
        //place an island to get around
        map.islands[11][10] = true;
        strategy.randomChoice = 1;

        //point for pirate position
        Point pirate = new Point(10, 10);
        Point ship = new Point(15, 15);

        //try first move to right, but its blocked
        strategy.moveUnit(pirate, ship, map);
       
        //so it should go down instead
        assertEquals(new Point(10,11), pirate);
    }


}


