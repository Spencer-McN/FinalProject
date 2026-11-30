package game;


import java.awt.Point;
import java.util.Observable;

//handle the ship coordinates tracking during movement
//the observable in the observer design pattern 
@SuppressWarnings("deprecation")
public class Ship extends Observable{

	Point Coords;
	
	//set a starting point using x and y in Point object
	public Ship() {
		Coords = new Point(OceanMap.START, OceanMap.START);
		
	}
	
	//return the location of the ship currently
	public Point getShipLocation() {
		return Coords;
	}
	
	//methods for each call of the ship
	//adjusting the coordinates in each direction by 1 and having bounds
	public void goEast( ) {
		if(Coords.x < OceanMap.SIZE - 1) {
			Coords.x = Coords.x + 1;
		}
		
	}
	
	public void goWest() {
		if(Coords.x > 0)
		{
			Coords.x = Coords.x - 1;
		}
		
	}
	
	public void goNorth() {
		if(Coords.y > 0)
		{
			Coords.y = Coords.y - 1;
		}
		
	}
	
	public void goSouth() {
		if(Coords.y < OceanMap.SIZE - 1)
		{
			Coords.y = Coords.y + 1;
		}
		
	}
	
	//update method that will notify all the ships observers a change has happened
	public void update() {
		setChanged();
		notifyObservers();
	}


}
