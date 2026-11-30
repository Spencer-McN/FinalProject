package game;

import static org.junit.jupiter.api.Assertions.*;

import game.BossMonster;
import game.OceanMap;
import game.StraightStrategy;
import org.junit.jupiter.api.BeforeEach;
import java.awt.Point;

import org.junit.jupiter.api.Test;

//Tests for the BossMonster class
public class BossMonsterTest {
    
    OceanMap map;
    Ship ship;

    //need these set up to test the methods
    @BeforeEach
    public void setUp() {
        map = new OceanMap();
        map.islands = new boolean[OceanMap.SIZE][OceanMap.SIZE];
        ship = new Ship();
    }

    @Test
    public void testBossCreation() {

        //make the boss
        BossMonster boss = BossMonster.getInstance(new Point(10,10), map);

        //check if something really there
        assertNotNull(boss);

        //check its on position desired
        assertEquals(new Point(10,10), boss.getBossPosition());
    }

    //a test for singleton pattern
    //should just give back the same object and be true
    @Test 
    public void testOnlyOneBoss()
    {
        BossMonster oneBoss = BossMonster.getInstance(new Point(10,10), map);
        BossMonster secondBoss = BossMonster.getInstance(new Point(11,11), map);

        //test if they are the same
        assertSame(oneBoss, secondBoss);
    }

    //Test observer pattern with the boss
    //Test composite with sub monsters on the boss
    //if ship moves, doesn boss and all sub monster move
    @Test
    public void testBossMovesAllSubMonsters()
    {
        //make boss
        BossMonster boss = BossMonster.getInstance(new Point(5,5), map);
        //set it to move straight strategy
        StraightStrategy move1 = new StraightStrategy();
        move1.randomChoice = 1;
        boss.setMoveStrategy(move1);

        StraightStrategy move2 = new StraightStrategy();
        move2.randomChoice = 1;
        //make sub monster and add it to boss
        SeaMonster subMonster = new SeaMonster(new Point(5,6), map, move2, ship);
        boss.addMonster(subMonster);

        //add boss as observer to ship
        ship.addObserver(boss);
        ship.update();

        //assert that it moved one over toward ship
        assertEquals(new Point(6,5), boss.getBossPosition());

        //assert that the sub monster also moved
        assertEquals(new Point(6,6), subMonster.monsterPosition);
    }

    //tests sinking functionality and composite pattern
    //that each sub monster sinks when the boss sinks
    @Test
    public void testBossSinks()
    {
        //make game to fire cannon
        Game game = new Game();
        //get rid of islands in way
        game.map.islands = new boolean[OceanMap.SIZE][OceanMap.SIZE];

        //make boss and sub monster
        BossMonster boss = BossMonster.getInstance(new Point(15,16), map);

        StraightStrategy move2 = new StraightStrategy();
        move2.randomChoice = 1;
        SeaMonster subMonster = new SeaMonster(new Point(15,17), map, move2, ship);
        //add it as sub monster to boss
        boss.addMonster(subMonster);

        

        //fire cannon at boss
        game.fireCannon("DOWN");

        //assert that the cannon hit boss position
        assertEquals(new Point(15,16), game.getLastHit());

        //assert both are gone 
        assertNull(game.getBossPosition());
        assertEquals(0, game.getMonstersPosition().size());
    }

}
