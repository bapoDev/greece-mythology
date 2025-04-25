package region;

import core.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import region.building.Exploitation;
import region.building.Farm;
import region.building.Port;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class BuildingTest {

    private Player p1;

    @BeforeEach
    void init() {
        this.p1 = new Player(0, "Unkindled One");
    }

    @Test
    public void testPlacePortBuilding() {
        int size = 10;
        Map map = new Map(size, size);
        map.generate();
        Port port = new Port(p1);
        map.placeBuilding(port, 1, 1);
        if(map.canPlaceBuilding(map.map[1][1])){
            assertEquals(port, map.map[1][1].getBuilding());
        }else{
			assertNull(map.map[1][1].getBuilding());
        }
    }

    @Test
    public void testPlaceHouseBuilding() {
        int size = 10;
        Map map = new Map(size, size);
        map.generate();
        Exploitation explo = new Exploitation(p1);
        map.placeBuilding(explo, 2, 2);

        if(map.canPlaceBuilding(map.map[2][2])){
            assertEquals(explo, map.map[2][2].getBuilding());
        }else{
			assertNull(map.map[2][2].getBuilding());
        }
    }

    @Test
    public void testPlaceFarmBuilding() {
        int size = 10;
        Map map = new Map(size, size);
        map.generate();
        Farm farm = new Farm(p1);
        map.placeBuilding(farm, 3, 3);
        
        if(map.canPlaceBuilding(map.map[3][3])){
            assertEquals(farm, map.map[3][3].getBuilding());
        }else{
			assertNull(map.map[3][3].getBuilding());
        }
    }
}
