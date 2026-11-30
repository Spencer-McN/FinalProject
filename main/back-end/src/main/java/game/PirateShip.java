package game;


import java.awt.Point;
import java.util.Observable;
import java.util.Observer;
import java.util.Random;

//the observer tracking the movement of the users ship
@SuppressWarnings("deprecation")
public class PirateShip implements Observer {
	//new users ship position it tracks
	Point shipPosition;
	Point piratePosition;
	MoveStrategy moveStrategy;
	OceanMap mapCopy;

	
	//constructor to place a pirate ship on the gird
	public PirateShip(OceanMap oceanMap, Point newShipPosition, MoveStrategy newMoveStrategy) {
		mapCopy = oceanMap;
		piratePosition = newShipPosition;
		moveStrategy = newMoveStrategy;
	}

	//the method that will be called whenever the ship notifies the observer of change
	@Override
	public void update(Observable o, Object arg) {
		//treat it as ship by casting
		Ship ship = (Ship)o;
		//get new users location
		shipPosition = ship.getShipLocation();
		//update and move the pirate ship with its movement strategy
		piratePosition = moveStrategy.moveUnit(piratePosition, shipPosition, mapCopy);
	}

	//can change the strategy of the pirate 
	public void setStrategy(MoveStrategy newMoveStrategy) {

		moveStrategy = newMoveStrategy;

	}

	//return type of movement strategy it is using for the picture it draws
	public MoveStrategy getStrategy() {
		return moveStrategy;

	}
	
	//return the location of the ship currently
	//need for cannon and collision detection
	public Point getShipLocation() {
		return piratePosition;
	}

}

