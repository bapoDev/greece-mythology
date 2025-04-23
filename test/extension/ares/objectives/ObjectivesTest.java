package extension.ares.objectives;

import core.Game;
import core.Player;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ObjectivesTest {

	@Test
	void TemporaryTest() {
		Game game = new Game(10,10, new Player[]{new Player(0, "Flying"), new Player(1, "Whale")});
		ArmyObj o1 = new ArmyObj(game);
		Conquer o2 = new Conquer(game);
		Invade o3 = new Invade(game);

		assertFalse(o1.isDone(game.playerList[0]));
		assertFalse(o2.isDone(game.playerList[0]));
		assertFalse(o3.isDone(game.playerList[0]));
	}


}
