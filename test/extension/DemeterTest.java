package extension;

import assets.Player;
import core.Game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DemeterTest {
    @Test
    public void testCheckScore() {
        Player[] pList = { new Player(0, "a"), new Player(1, "b") };
        Game game = new Game(10,pList);
        Demeter dem = new Demeter(game);

        pList[0].addScore(11);
        assertFalse(dem.checkScore(0));
        pList[0].addScore(1);
        assertTrue(dem.checkScore(0));
        pList[0].addScore(15);
        assertTrue(dem.checkScore(0));
    }
}
