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


    //test left movement
    @Test
    public void testLeftMovement() {

        //pick choice for random movement so can be tested
        strategy.randomChoice = 1;
        //starting point for pirate
        Point pirate = new Point(10, 10);

        //move toward ship tochange the pirate point
        strategy.moveUnit(pirate, new Point(5, 10), map);

        //it should have moved one square left
        assertEquals(new Point(9,10), pirate);

    }

    //test up movement
    @Test
    public void testUpMovement() {

        //pick choice for random movement so can be tested
        strategy.randomChoice = 1;
        //starting point for pirate
        Point pirate = new Point(10, 10);

        //move toward ship tochange the pirate point
        strategy.moveUnit(pirate, new Point(10, 5), map);

        //it should have moved one square up
        assertEquals(new Point(10,9), pirate);

    }

    //test down movement
     @Test
    public void testDownMovement() {

        //pick choice for random movement so can be tested
        strategy.randomChoice = 1;
        //starting point for pirate
        Point pirate = new Point(10, 10);

        //move toward ship to change the pirate point
        strategy.moveUnit(pirate, new Point(10, 15), map);

        //it should have moved one square down
        assertEquals(new Point(10,11), pirate);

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


    //testing that strategy pattern lets you swap strategy at runtime
    @Test
    public void testStrategyCanBeChanged() {
         strategy.randomChoice = 1;

        //make ship
        Ship ship = new Ship();
        //make pirate
        PirateShip pirate = new PirateShip(map, new Point(10, 10), strategy);
        //add pirate as an observer
        ship.addObserver(pirate);

        //ship moves so pirate moves right one cell
        ship.update();
        
        //change the strategy for pirate
        pirate.setStrategy(new DiagonalStrategy());

        //test its strategy is set
        assertEquals("diagonal", pirate.getStrategy().getName());

        //test movement is now diagonal
        ship.update();
        assertEquals(new Point(12,11), pirate.getShipLocation());
    }
}


