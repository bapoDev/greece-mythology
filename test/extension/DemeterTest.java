package extension;

import core.Player;
import core.Game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DemeterTest {
    @Test
    public void testCheckScore() {
        Player[] pList = { new Player(0, "a"), new Player(1, "b") };
        Game game = new Game(10, 10, pList);
        Demeter dem = new Demeter(game, game.map);

        pList[0].setScore(11);
        assertFalse(dem.checkVictory(0));
        pList[0].setScore(12);
        assertTrue(dem.checkVictory(0));
        pList[0].setScore(15);
        assertTrue(dem.checkVictory(0));
    }
}
