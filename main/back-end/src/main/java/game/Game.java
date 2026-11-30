package game;

import java.util.ArrayList;
import java.awt.Point;
import java.util.List;

import game.GameFactory;
import game.Monsters;


//an instance of the game to hold everything that is happening
//uses factory to create the games elements like pirates, treasure, and monsters
//also hold the map and the user's ship
//and handles winning or losing the game
//and firing the cannonballs and attacking units
public class Game {
    //the map
    OceanMap map;
    //users ship
    Ship ship;
    //list of all pirates in game
    List<PirateShip> pirates;
    //list of all monsters in the game, but just boss here actually
    List<Monsters> monsters;
    //the treasures location 
    Point treasure;
    //flags for winning or losing
    boolean gameOver = false;
    boolean wonGame = false;
    //the boss monster
    BossMonster bossMonster;
    //counts trackig boost and cannonballs left
    int boostsLeft = 3;
    int cannonsLeft = 3;

    //flag for is boss is sunk or not
    boolean bossDefeated = false;
    //location of cannonball hits to draw image
    Point lastHit = null;
    //get factorys name for the level
    String levelName;

    //distance the boost will move the ship
    static final int BOOST_DISTANCE = 6;


    //a new game with no level
    public Game() {
        //default set to normal
        this("normal");
    }

    //constructor with actual level passed to it
    public Game(String level) {
        
        //create the map and users ship
        map = new OceanMap();
        ship = new Ship();
        Point start = ship.getShipLocation();

        //make the treasure with a random location farther away
        //10 cells away set here
        treasure = map.rndOpenSpot(start, 10);

        //Game Factory to make everything
        //Abstract factory pattern to any game factory
        GameFactory factory;
        
        //based on string for level, make that factory 
        if(level != null && level.equals("hard"))
        {
            factory = new HardGameFactory(map, ship, treasure);
        }
        else {
            factory = new NormalGameFactory(map, ship, treasure);
        }
        
        levelName = factory.getName();

        //use factory to create the pirate ships and boss monsters
        pirates = factory.createPirateShips();
        monsters = new ArrayList<>();
        bossMonster = factory.createBossMonster();
        monsters.add(bossMonster);

        //make the pirate ships and monster observe the users ship
        for (PirateShip p : pirates) {
            ship.addObserver(p);
        }

        ship.addObserver(bossMonster);
    }

    //getters for game state
    public OceanMap getOceanMap() {
        return map;
    }

    //getter for ship
    public Ship getShip() {
        return ship;
    }

    //getter for pirate ships
    public List<PirateShip> getPirates() {
        return pirates;
    }

    //getter for monsters positions
    public List<Point> getMonstersPosition() {
        List<Point> positions = new ArrayList<>();
        for (Monsters m : monsters) {
            positions.addAll(m.getMonsterLocations());
        }
        return positions;
    }

    //getter for boss position
    public Point getBossPosition() {
        if(bossDefeated)
        {
            //if null, the won't be drawn
            return null;
        }
        return bossMonster.getBossPosition();
    }

    //getter for treasure location
    public Point getTreasure() {
        return treasure;
    }

    //getter for level name of the current game
    public String getLevel() {
        return levelName;
    }

    //check if the game is over
    public boolean checkGameOver() {
        return gameOver;
    }

    //check if the player has won the game
    public boolean checkWin() {
        return wonGame;
    }

    //basic move for users ship with no boost, just calls other move with boost set to false
    public void move(String direction) {
        move(direction, false);
    }

    //move for user ship with optional boost flag
    //true when the user is holding down shift
    public void move(String direction, boolean boostFlag) {
        
        //reset last cannonball position drawn
        lastHit = null;
        Point position = ship.getShipLocation();

        //check if game over or valid call for direction
        //ignores all key presses in those scenarios
        if (gameOver || direction == null || wonGame)
        {
            return;
        }

        //check if boost is not used cases
        if(boostsLeft <= 0 || boostFlag == false)
        {
            //if so, do normal movement 
            switch (direction.toUpperCase()) {
                //move in direction given
                //check each time if possible movemnt is blocked by island or not
                //if not, just return, if valid, move that way and change position
                case "RIGHT":
                    if(map.checkBlocked(position.x+1, position.y))
                    {
                        return;
                    }
                
                    ship.goEast(); 
                    break;
                case "LEFT":  
                    if(map.checkBlocked(position.x-1, position.y))
                    {
                        return;
                    }
                    ship.goWest(); 
                    break;
                case "UP":    
                    if(map.checkBlocked(position.x, position.y-1))
                    {
                        return;
                    }
                    ship.goNorth(); 
                    break;
                case "DOWN":  
                    if(map.checkBlocked(position.x, position.y+1))
                    {
                        return;
                    }
                    ship.goSouth(); 
                    break;
            }

            //update following observer ships and monster
            ship.update(); 

            //check if game lost, won conditions
            checkCondition();
            return;
        }
        else
        {
            //if speed boost enabled and true

            //track how many times moved
            int movedCount = 0;

            //make movement a loop that will move the full set boost distance
            for(int i = 0; i < BOOST_DISTANCE; i++)
            {

                position = ship.getShipLocation();
                //track if space ahead is blocked
                boolean blocked = false;

                //same direction checks as normal movemnt
                //but does not end on one movment, just sets blocked path
                switch (direction.toUpperCase()) {
                    case "RIGHT":
                        if(map.checkBlocked(position.x+1, position.y))
                        {
                            //does not return, just sets to blocked path
                            blocked = true;
                        }
                        else
                        {
                            //moves in a direction
                            ship.goEast(); 
                        }
            
                        break;
                    case "LEFT":  
                        if(map.checkBlocked(position.x-1, position.y))
                        {
                            blocked = true;
                        }
                        else
                        {
                            ship.goWest(); 
                        }
                        break;
                    case "UP":    
                        if(map.checkBlocked(position.x, position.y-1))
                        {
                            blocked = true;
                        }
                        else
                        {
                            ship.goNorth(); 
                        }
                        break;
                    case "DOWN":  
                        if(map.checkBlocked(position.x, position.y+1))
                        {
                            blocked = true;
                        }
                        else
                        {
                            ship.goSouth(); 
                        }
                        break;

                } //end switch

                //then if its actually blocked on any loop, then leave loop
                if(blocked)
                {
                    break;
                }
                
                //add to move count 
                movedCount++;
        
                //check if game is lost or won
                checkCondition();

                //if so, leave movement now
                if (gameOver || wonGame) {
                    return;
                }
                
                
            }

            //if no movement, leave right away too and no boost used
            if(movedCount == 0)
            {
                return;
            }

            //update following observer ships and monster
            ship.update(); 

            //check to see if pirates now collide with ship and game over
            checkCondition();

            //lower boost available 
            boostsLeft--;
            return;
    
        
        }
    }

    //getter for boosts left
    public int getBoostsLeft() {
        return boostsLeft;
    }

    //getter for cannons left
    public int getCannonsLeft() {
        return cannonsLeft;
    }

    //getter for last hit point of cannonball
    public Point getLastHit() {
        return lastHit;
    }

    //hit method cannon calls on each point of map it goes across
    public boolean hit(Point hitPoint)
    {
        //check if the pirates position is on any of the hit locations passed
        for(PirateShip p : pirates) {
            if(p.getShipLocation().equals(hitPoint)) {
                //if so, remove pirate and delete it from observers
                pirates.remove(p);
                ship.deleteObserver(p);
                return true;
            }
        }

        //check to see oif the boss monsters is alive
        if(bossDefeated == false)
        {
            //if still alive, then can check if any of their positions are hit
            if(getBossPosition().equals(hitPoint)) {
                //if its boss monster hit, then all monsters destroyed
                bossDefeated = true;
                //remove them
                monsters.remove(bossMonster);
                ship.deleteObserver(bossMonster);
                return true;
            }

            //then check if sub monsters in boss monster are hit individually
             if(bossMonster.sinkMonster(hitPoint))
            {
                return true;
            }
        }

        //return false if nothing hit
        return false;
    }

    //method to fire cannon in a passed in direction
    public void fireCannon(String direction)
    {
        //reset last hit 
        lastHit = null;
        //check if game is over or out of cannonballs
        if(gameOver || wonGame || direction == null || cannonsLeft <= 0) 
        {
            return;
        }

        direction = direction.toUpperCase();

        //movement trackers
        int x = 0;
        int y = 0;

        //create the cannonball where the users ship is currently 
        Point cannonBall = new Point(ship.getShipLocation());

        //determine change in x and y based on direction
        switch(direction)
        {
            case "RIGHT":
                x=1;
                break;
            case "LEFT":
                x=-1;
                break;
            case "UP":
                y=-1;
                break;
            case "DOWN":
                y=1;
                break;
            default:
                return;
        }

        //use one and decrease cannonballs left
        cannonsLeft--;

        //move the cannonball until hit someting or hit bounds
        while(true)
        {
            //moves cannoball to incrementally by x and y each loop
            cannonBall.translate(x, y);

            //check if cannonball is blocked in movement
            if(map.checkBlocked(cannonBall.x, cannonBall.y))
            {
                //if so, break out of loop
                break;
            }

            //check if cannonball hits a target
            if(hit(cannonBall))
            {
                //set the last hit point if does
                lastHit = new Point(cannonBall);
                break;
            }
        }   

       //firing uses a turn like move so monster and ships move once too
       ship.update();
       //see if game ends
       checkCondition();

    }

    //the method to call in other methods to check if game won or lost
    public void checkCondition() {
        Point shipLocation = ship.getShipLocation();

        //check to see if pirates now collide with ship and game over
            for (PirateShip p : pirates) {
                //if location is same
                if (p.getShipLocation().equals(ship.getShipLocation())) {
                    gameOver = true;
                }
            }

            //check to see if monsters now collide with ship and game over
            for (Monsters m : monsters) {
                //if same location
                if (m.getMonsterLocations().contains(ship.getShipLocation())) {
                    gameOver = true;
                }
            }
            
            //check to see if treasure found and game won
            if (ship.getShipLocation().equals(treasure)) {
                wonGame = true;
            }
    }


}

