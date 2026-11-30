package game;

import java.awt.Point;
import java.util.List;

import game.BossMonster;
import game.PirateShip;
import game.StraightStrategy;

//concrete class of a game factory to have a normal game made
public class NormalGameFactory extends GameFactory {

    //constructor that just uses the parent class constructor to make it
    public NormalGameFactory(OceanMap newMap, Ship newShip, Point newTreasure) {
        super(newMap, newShip, newTreasure);
    }

    //method to create the pirates
    @Override
    public List<PirateShip> createPirateShips() {
        List<PirateShip> pirates = new java.util.ArrayList<>();
        //makes 3 of them
        //2 striaght movement, one diagonal
        pirates.add(new PirateShip(map, rndOpenSpotSafe(), new StraightStrategy()));
        pirates.add(new PirateShip(map, rndOpenSpotSafe(), new DiagonalStrategy()));
        pirates.add(new PirateShip(map, rndOpenSpotSafe(), new StraightStrategy()));
        return pirates;
    }

    //create monsters for normal game
    @Override
    public List<SeaMonster> createMonsters() {
        List<SeaMonster> monsters = new java.util.ArrayList<>();
        // makes 2 monsters that will be sub monsters
        monsters.add(new SeaMonster(rndOpenSpotSafe(), map, new StraightStrategy(), ship));
        monsters.add(new SeaMonster(rndOpenSpotSafe(), map, new StraightStrategy(), ship));

        return monsters;
    }

    //method to creat boss monster and adds its sub monsters
    @Override
    public BossMonster createBossMonster() {
        //make the boss monster
        BossMonster boss = BossMonster.getInstance(rndOpenSpotSafe(), map);
        //set its strategy for movement 
        boss.setMoveStrategy(new StraightStrategy());

        //add all the sea monsters
        for(SeaMonster seaMonster : createMonsters()) {
            boss.addMonster(seaMonster);
        }
    
        return boss;
    }

    //method to return name of this game factory type
    //the level
    @Override
    public String getName() {
        return "Normal Game";
    }

}
