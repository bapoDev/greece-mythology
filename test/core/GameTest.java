package core;

import extension.ares.Ares;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import extension.Extension;

public class GameTest {

	@Test
	public void testGameInitialization() {
		Player[] players = { new Player(0, "Player1"), new Player(1, "Player2") };
		Game game = new Game(10, players);
		assertNotNull(game.map);
		assertEquals(10, game.map.size);
		assertArrayEquals(players, game.playerList);
	}

	@Test
	public void testSetCurrentTurn() {
		Player[] players = { new Player(0, "Player1"), new Player(1, "Player2") };
		Game game = new Game(10, players);
		game.setCurrentTurn(1);
		assertEquals(1, game.getCurrentTurn());
	}

	@Test
	public void testEndGame() {
		Player[] players = { new Player(0, "Player1"), new Player(1, "Player2") };
		Game game = new Game(10, players);
		game.endGame(players[0]);
		assertFalse(game.getIsPlaying());
	}

	@Test
	public void testSetExtension() {
		Player[] players = { new Player(0, "Player1"), new Player(1, "Player2") };
		Game game = new Game(10, players);
		Extension ext = new Ares(game);
		game.setExt(ext);
		assertThrows(IllegalStateException.class, () -> game.setExt(ext));
	}
}