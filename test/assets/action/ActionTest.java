package assets.action;

import core.Game;
import core.Player;
import region.building.Building;
import region.building.*;
import assets.item.*;
import assets.*;
import region.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ActionTest {
    private Player player;
    private Game game;
    private BuyAction buyAction;
    private BuildAction buildAction;
    private TradeAction tradeAction;
    private TradeWithPort portTradeAction;
    private UpgradeAction upgradeAction;

    @BeforeEach
    void setUp() {
        player = new Player(1, "Jeff");
        game = new Game(10,10, new Player[]{player});
        buyAction = new BuyAction(player, game);
        buildAction = new BuildAction(player, new Map(5, 5), game);
        tradeAction = new TradeAction(player);
        portTradeAction = new TradeWithPort(player);
        upgradeAction = new UpgradeAction(player, new Map(5, 5));
    }

    @Test
    void testBuyAction_CanBuyItem() {
        Item item = new PhantomDagger(player, game);
        player.addResources(Resource.WOOD, 10);
        player.addResources(Resource.SHEEP, 10);
        player.addResources(Resource.WHEAT, 10);
        player.addResources(Resource.ORES, 10);
        assertTrue(buyAction.canBuyItem(item));
    }

    @Test
    void testBuyAction_CannotBuyItem() {
        Item item = new PhantomDagger(player, game);
        assertFalse(buyAction.canBuyItem(item));
    }

    @Test
    void testBuildAction_CanBuild() {
        Building building = new Farm(player);
        player.addResources(Resource.WOOD, 10);
        player.addResources(Resource.SHEEP, 10);
        player.addResources(Resource.WHEAT, 10);
        player.addResources(Resource.ORES, 10);
        assertTrue(buildAction.canBuild(building));
    }

    @Test
    void testBuildAction_CannotBuild() {
        Building building = new Farm(player);
        assertFalse(buildAction.canBuild(building));
    }


    @Test
    void testTradeAction_CanTrade() {
        player.addResources(Resource.WOOD, 3);
        assertTrue(tradeAction.canTrade(Resource.WOOD));
    }

    @Test
    void testTradeAction_CannotTrade() {
        player.addResources(Resource.WOOD, 2);
        assertFalse(tradeAction.canTrade(Resource.WOOD));
    }

    @Test
    void testTradeWithPortAction_CanTrade() {
        player.addResources(Resource.WOOD, 2);
        assertTrue(portTradeAction.canTrade(Resource.WOOD));
    }

    @Test
    void testTradeWithPortAction_CannotTrade() {
        player.addResources(Resource.WOOD, 1);
        assertFalse(portTradeAction.canTrade(Resource.WOOD));
    }

    @Test
    void testUpgradeAction_CanUpgrade() {
        Building building = new Farm(player);
        player.addResources(Resource.WOOD, 2);
        player.addResources(Resource.WHEAT, 1);
        player.addResources(Resource.SHEEP, 1);
        assertTrue(upgradeAction.canUpgrade(building));
    }

    @Test
    void testUpgradeAction_CannotUpgrade() {
        Building building = new Farm(player);
        assertFalse(upgradeAction.canUpgrade(building));
    }
}
