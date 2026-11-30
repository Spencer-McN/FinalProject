package game;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

//turns the game into JSON that can be sent to the front end
//App.java will call GameState.forGame(game) to get what it needs to make page
public class GameState {

    //Jackson needs these to all be public 
    //to make them 'name':value pairs
    //they all are the same names on the front end

    //size of the map
    public int size;
    //every cell of map, and if its and island
    public List<Cell> cells;
    //users ship location on map
    public Point ship;

    //every pirate, monster, boss, treasure spot on map
    public List<PirateSpot> pirates;
    public List<Point> monsters;
    public Point bossMonster;
    public Point treasure;

    //conditions and counts 
    public boolean gameOver;
    public boolean won;
    public int boostsLeft;
    public int cannonsLeft;

    //where cannon last hit
    public Point lastHit;
    //name of level 
    public String level;


    //a cell to be one spot on map and to store if island is placed there
    public static class Cell {
        public int x;
        public int y;
        public boolean island;

        //constructor for cell with x and y coords and flag if island is there
        Cell(int newX, int newY, boolean newIsland) {
            x = newX;
            y = newY;
            island = newIsland;
        }
    }

    //a pirate spot to store location and the strategy the pirate is using there
    //strategy chooses image to draw
    public static class PirateSpot {
       public int x;
       public int y;
       public String movementStrategy;

       PirateSpot(Point p, String newStrategy) {
           x = p.x;
           y = p.y;
           movementStrategy = newStrategy;
       }
   }
   
    //construct a game state from current values of elements  
    //static so can call for its own game state
    public static GameState forGame(Game game) {

        //create the new game state 
        GameState state = new GameState();

        state.size = OceanMap.SIZE;
        state.cells = getCells(game);
        state.ship = game.getShip().getShipLocation();
        state.pirates = getPirates(game);
        state.monsters = getMonsters(game);
        state.treasure = game.getTreasure();
        state.gameOver = game.checkGameOver();
        state.won = game.checkWin();
        state.boostsLeft = game.getBoostsLeft();
        state.cannonsLeft = game.getCannonsLeft();
        state.level = game.getLevel();

        //set bossMonster if it exists in the game, not sunk
        if(game.getBossPosition() != null)
        {
            state.bossMonster = game.getBossPosition();
        }
           
        //set lastHit if there actually was a hit
        if(game.getLastHit() != null)
        {
            state.lastHit = game.getLastHit();
        }
        return state;
   }

   //get the actual map with all the cells made for each square
   //left to right, top to bottom
   private static List<Cell> getCells(Game game) {
        //array to store all the cells
        List<Cell> cells = new ArrayList<>();
        for(int y = 0; y < OceanMap.SIZE; y++) {
            for(int x = 0; x < OceanMap.SIZE; x++) {
            
                //make all of them and store them
                cells.add(new Cell(x, y, game.getOceanMap().checkIsland(x, y)));
            }
        }
        return cells;

   }    

   //method to store and make all the locations of the pirates
   private static List<PirateSpot> getPirates(Game game) {
        //array to store them
        List<PirateSpot> pirates = new ArrayList<>();

        //go through each pirate and make spot for each
        for(PirateShip pirate : game.getPirates()) {
            pirates.add(new PirateSpot(pirate.getShipLocation(), pirate.getStrategy().getName()));
        }
        return pirates;
   }
 
   //same method for monsters but their locations are already stored
   private static List<Point> getMonsters(Game game) {
       return game.getMonstersPosition();
   }


}
