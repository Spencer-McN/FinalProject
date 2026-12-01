package game;

import java.util.Random;
import java.awt.Point;

//Map to store the grid ocean the ship is sailing on
public class OceanMap {

	//constants
	//size to control the map dimensions
	public static final int SIZE = 30;
	//the start point for users ship
	public static final int START = SIZE / 2;
	//number of islands spawned
	public static final int ISLAND_COUNT = 20;

	//grid is storing booleans
	//true when taken space, false when free for use still
	boolean[][] grid = new boolean[SIZE][SIZE];
	boolean[][] islands = new boolean[SIZE][SIZE];
	Random rand = new Random();
	int randomX;
	int randomY;
	
	//constructor
	public OceanMap() {
		
		//starting point for users ship
		grid[START][START] = true;
		//makes all the desired amount of islands on the map
		placeIslands(ISLAND_COUNT);
	}
	
	//return the generated map
	public boolean[][] getMap() {
		return grid;
	}

	//check if island is at a location of x and y
	//game state uses to make that spot green
	public boolean checkIsland(int x, int y) {
		return islands[x][y];
	}

	//check if x and y are on the map and legal spots
	public boolean checkBounds(int x, int y) {
		return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
	}

	//check if spot is blocked by bounds or islands
	//
	public boolean checkBlocked(int x, int y) {
		return (checkBounds(x, y) == false) || islands[x][y];
	}

	//randomly make islands across the grid
	public void placeIslands(int islandCount) {
		
		//track amount placed
		int count = 0;
		
		//loop through possible cells, placing islands at random until desired amount
		while(count < islandCount)
		{
			//get random numbers
			randomX = rand.nextInt(SIZE);
			randomY = rand.nextInt(SIZE);
			//only use if nothing is there and within bounds
			if(grid[randomX][randomY] == false && checkBounds(randomX, randomY))
			{
				//mark as used
				grid[randomX][randomY] = true;
				islands[randomX][randomY] = true;
				count++;
			}
		}
		
	}

	//find a spot to place things on the map like islands, ships, monsters
	//from is users spot to stay away from
	//safedistance away from user
	public Point rndOpenSpot(Point from, int safeDistance) {

		//keep trying until spot found
		while(true) {

			//get random x and y
			randomX = rand.nextInt(SIZE);
			randomY = rand.nextInt(SIZE);

			//check if valid, not used and in bounds
			if(grid[randomX][randomY] == false && checkBounds(randomX, randomY)) {
				
				//make sure it is also safe distance away
				if(Math.abs(randomX - from.x) >= safeDistance && Math.abs(randomY - from.y) >= safeDistance) {
					grid[randomX][randomY] = true;
					return new Point(randomX, randomY);
				}
			}


		}
	}

}
