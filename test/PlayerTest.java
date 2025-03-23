import core.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    void testGetInventory() {
        HashMap<String, Integer> inventory = player.getInventory();
        assertEquals(0, inventory.get("wood"));
        assertEquals(0, inventory.get("sheep"));
        assertEquals(0, inventory.get("wheat"));
        assertEquals(0, inventory.get("ore"));
    }

    @Test
    void testAddResourcesValid() {
        player.addResources("wood", 5);
        assertEquals(5, player.getInventory().get("wood"));
    }

    @Test
    void testAddResourcesInvalid() {
        assertThrows(IllegalArgumentException.class, () -> player.addResources("gold", 3));
    }

    @Test
    void testExchangeResourcesValid() {
        player.addResources("wood", 3);
        player.exchangeResources("wood", "sheep");
        assertEquals(0, player.getInventory().get("wood"));
        assertEquals(1, player.getInventory().get("sheep"));
    }

    @Test
    void testExchangeResourcesInvalid() {
        assertThrows(IllegalArgumentException.class, () -> player.exchangeResources("wood", "sheep"));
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
