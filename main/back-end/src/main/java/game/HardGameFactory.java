package game;

import java.awt.Point;
import java.util.List;

import game.BossMonster;
import game.PirateShip;
import game.StraightStrategy;

//concrete class of a game factory to have a normal game made
public class HardGameFactory extends GameFactory {

    //constructor that just uses the parent class constructor to make it
    public HardGameFactory(OceanMap newMap, Ship newShip, Point newTreasure) {
        super(newMap, newShip, newTreasure);
    }

    //method to create the pirates
    @Override
    public List<PirateShip> createPirateShips() {
        List<PirateShip> pirates = new java.util.ArrayList<>();
        //make 4 range pirates
        for(int i = 0; i < 4; i++) {
            pirates.add(new PirateShip(map, rndOpenSpotSafe(), new RangeStrategy()));
        }
        return pirates;
    }

    //create monsters for normal game
    @Override
    public List<SeaMonster> createMonsters() {
        List<SeaMonster> monsters = new java.util.ArrayList<>();
        // makes 12 monsters that will be sub monsters
        for(int i = 0; i < 25; i++)
        {
            monsters.add(new SeaMonster(rndOpenSpotSafe(), map, new StraightStrategy(), ship));
        }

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
        return "Hard Game";
    }

}
