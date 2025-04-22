package assets;

import assets.item.PhantomDagger;
import assets.item.Thief;
import assets.item.Warrior;
import core.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import core.Player;
import region.building.*;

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
		player.setScore(10);
		assertEquals(10, player.getScore());
	}

	@Test
	void testCheckVictory() {
		player.setScore(12);
		assertTrue(player.checkVictory());
	}

	@Test
	void testGetters() {
		assertEquals(1, player.getPlayerId());

		player.addItem(new Warrior());
		player.addItem(new PhantomDagger(player, new Game(10,10,new Player[]{player})));
		player.addItem(new Thief());
		assertEquals(3, player.getInventory().size());

		player.addBuilding(new Farm(player));
		assertEquals(1, player.getBuildingList().size());
	}
}
