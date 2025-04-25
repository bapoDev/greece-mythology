package extension.ares.objectives;

import core.Game;
import core.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import region.Map;
import region.Tile;
import region.building.Farm;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ObjectivesTest {

	Player p1;
	Player p2;
	Game game;

	@BeforeEach
	void init() {
		this.p1 = new Player(0, "Flying");
		this.p2 = new Player(1, "Whale");
		this.game = new Game(20, 20, new Player[]{p1, p2});

	}

	@Test
	void ConquerTest() {
		Conquer obj = new Conquer(game);

		Map map = game.map;
		for (int i = 0; i < 15; i++) {
			Tile tile = map.getTile(i, 0);
			tile.setBuilding(new Farm(p1));
		}

		assertTrue(obj.isDone(p1));
		assertFalse(obj.isDone(p2));
	}

	@Test
	void ArmyObjTest() {
		ArmyObj obj = new ArmyObj(game);

		p1.addWarriors(49);
		assertFalse(obj.isDone(p1));

		p1.addWarriors(1);
		assertTrue(obj.isDone(p1));
	}

	@Test
	void InvadeTest() {
		Invade obj = new Invade(game);

		int targetIsland = obj.goal;
		for (int x = 0; x < game.map.length; x++) {
			for (int y = 0; y < game.map.width; y++) {
				if (game.map.islandMap[x][y] == targetIsland) {
					Tile tile = game.map.getTile(x, y);
					tile.setBuilding(new Farm(p1));
					break;
				}
			}
		}

		assertTrue(obj.isDone(p1));
		assertFalse(obj.isDone(p2));
	}


}
