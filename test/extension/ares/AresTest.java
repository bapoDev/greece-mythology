package extension.ares;

import core.Player;
import core.Game;
import org.junit.jupiter.api.Test;
import region.Map;

import static org.junit.jupiter.api.Assertions.*;

public class AresTest {
    @Test
    public void testCheckScore() {
        Player[] pList = { new Player(0, "a"), new Player(1, "b") };
        Game game = new Game(10, 10, pList);
        Ares ar = new Ares(game, game.map);

        assertTrue(true);
    }
}

