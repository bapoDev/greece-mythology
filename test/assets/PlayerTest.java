package assets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import assets.Resource;
import core.Player;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;

public class PlayerTest {
    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player(1, "TestPlayer");
    }

    @Test
    void testGetName() {
        assertEquals("TestPlayer", player.getName());
    }

    @Test
    void testGetRessources() {
        HashMap<Resource, Integer> ressources = player.getResources();
        assertEquals(0, ressources.get(Resource.WOOD));
        assertEquals(0, ressources.get(Resource.SHEEP));
        assertEquals(0, ressources.get(Resource.WHEAT));
        assertEquals(0, ressources.get(Resource.ORES));
    }

    @Test
    void testAddResourcesValid() {
        player.addResources(Resource.WOOD, 5);
        assertEquals(5, player.getResources().get(Resource.WOOD));
    }


    @Test
    void testExchangeResourcesValid() {
        player.addResources(Resource.WOOD, 3);
        player.exchangeResources(Resource.WOOD, Resource.SHEEP);
        assertEquals(0, player.getResources().get(Resource.WOOD));
        assertEquals(1, player.getResources().get(Resource.SHEEP));
    }

    @Test
    void testExchangeResourcesInvalid() {
        assertThrows(IllegalArgumentException.class, () -> player.exchangeResources(Resource.WOOD, Resource.SHEEP));
    }

    @Test
    void testAddScore() {
        player.addScore(10);
        assertEquals(10, player.getScore());
    }

    @Test
    void testCheckVictory() {
        player.addScore(12);
        assertTrue(player.checkVictory());
    }
}
