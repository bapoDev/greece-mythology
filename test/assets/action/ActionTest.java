package assets.action;

import assets.Biomes;
import assets.Resource;
import assets.item.Thief;
import core.Game;
import core.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import region.Map;
import region.Tile;
import region.building.Army;
import region.building.Building;
import region.building.Farm;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class ActionTest {
    private Player player;
	private BuyAction buyAction;
    private BuildAction buildAction;
    private TradeAction tradeAction;
    private UpgradeAction upgradeAction;
    private AresBaseAction aresBaseAction;
    private DemeterBaseAction demeterBaseAction;
    private AttackAction attackAction;
    private TrainWarriorAction trainWarriorAction;

    @BeforeEach
    void setUp() {
        player = new Player(1, "Jeff");
		Game game = new Game(10, 10, new Player[]{player});
        buyAction = new BuyAction(player, game);
        buildAction = new BuildAction(player, new Map(5, 5), game);
        tradeAction = new TradeAction(player);
        upgradeAction = new UpgradeAction(player, new Map(5, 5));
        aresBaseAction = new AresBaseAction(player, new Map(5, 5));
        demeterBaseAction = new DemeterBaseAction(player, new Map(5, 5));
        attackAction = new AttackAction(player, game);
        trainWarriorAction = new TrainWarriorAction(player);
    }

    @Test
    void testBuyAction_Run() {
        player.addResources(Resource.WOOD, 10);
        player.addResources(Resource.SHEEP, 10);
        player.addResources(Resource.WHEAT, 10);
        player.addResources(Resource.ORES, 10);
        buyAction.Buy(new Thief());
        assertEquals(9, player.getResources().get(Resource.WHEAT));
        assertEquals(9, player.getResources().get(Resource.ORES));
        assertEquals(9, player.getResources().get(Resource.WOOD));
    }

    @Test
    void testBuyAction_PrintItems() {
        String items = buyAction.printItems();
        assertNotNull(items);
        assertTrue(items.contains("Phantom Dagger"));
    }

    @Test
    void testBuildAction_Run_Success() {
        player.addResources(Resource.WOOD, 10);
        player.addResources(Resource.SHEEP, 10);
        player.addResources(Resource.WHEAT, 10);
        player.addResources(Resource.ORES, 10);
        Tile tile = new Tile(Biomes.FOREST, 1,1);
        buildAction.build(new Farm(player), tile);
		assertInstanceOf(Farm.class, tile.getBuilding());
    }

    @Test
    void testTradeAction_Run_Success() {
        player.addResources(Resource.WOOD, 3);
        tradeAction.trade(Resource.WOOD, Resource.ORES);
        assertEquals(0, player.getResources().get(Resource.WOOD));
        assertEquals(1, player.getResources().get(Resource.ORES));
    }

    @Test
    void testTradeAction_PrintResource() {
        String resources = tradeAction.printResource();
        assertNotNull(resources);
        assertTrue(resources.contains("WOOD"));
    }


    @Test
    void testUpgradeAction_PrintBuilding() {
        String buildings = upgradeAction.printBuilding();
        assertNotNull(buildings);
    }

    @Test
    void testAresBaseAction_Run() {
        Tile tile = new Tile(Biomes.FOREST, 1,1);
        aresBaseAction.build(new Farm(player), tile);
        assertInstanceOf(Farm.class, tile.getBuilding());
    }

    @Test
    void testDemeterBaseAction_Run() {
        Tile tile = new Tile(Biomes.FOREST, 1,1);
        demeterBaseAction.build(new Farm(player), tile);
        assertInstanceOf(Farm.class, tile.getBuilding());
    }

    @Test
    void testAttackAction_Run() {
        Player p2 = new Player(1, "Carl Johnson");
        Tile t1 = new Tile(Biomes.FOREST, 0,0);
        Tile t2 = new Tile(Biomes.PLAIN, 1,1);

        t1.setBuilding(new Army(player));
        t2.setBuilding(new Army(p2));
        attackAction.battle(player, new Tile[]{t1, t2});

        assertTrue(t1.getBuilding().getWarriors() == 5 && t2.getBuilding().getWarriors() == 10
        || t1.getBuilding().getWarriors() == 10 && t2.getBuilding().getWarriors() == 5);
    }

    @Test
    void testTrainWarriorAction_Run_Success() {
        player.addResources(Resource.SHEEP, 10);
        player.addResources(Resource.ORES, 10);
        player.addResources(Resource.WHEAT, 10);

        InputStream sysInBackup = System.in;
        ByteArrayInputStream in = new ByteArrayInputStream("1".getBytes());
        System.setIn(in);

        trainWarriorAction.run();

        System.setIn(sysInBackup);

        assertEquals(5, player.getWarriors());
        assertEquals(9, player.getResources().get(Resource.ORES));
        assertEquals(8, player.getResources().get(Resource.WHEAT));
        assertEquals(8, player.getResources().get(Resource.SHEEP));
    }
}