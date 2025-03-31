package extension.ares.objectives;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ObjectivesTest {

	@Test
	void TemporaryTest() {
		ArmyObj o1 = new ArmyObj();
		Conquer o2 = new Conquer();
		Invade o3 = new Invade();

		assertFalse(o1.isDone());
		assertFalse(o2.isDone());
		assertFalse(o3.isDone());
	}


}
