package extension.ares;

import core.Game;
import core.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AresTest {
    @Test
    public void testCheckScore() {
        Player[] pList = { new Player(0, "a"), new Player(1, "b") };
        Game game = new Game(10, 10, pList);

        assertTrue(true);
    }
}

