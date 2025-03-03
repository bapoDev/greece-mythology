package region;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import region.building.Building;
import region.building.Port;
import region.building.Exploitation;
import region.building.Farm;

public class BuildingTest {

    @Test
    public void testPlacePortBuilding() {
        int size = 10;
        Map map = new Map(size);
        map.generate();
        Port port = new Port();
        map.placeBuilding(port, 1, 1);
        if(map.canPlaceBuilding(map.map[1][1])){
            assertEquals(port, map.map[1][1].getBuilding());
        }else{
            assertEquals(null,  map.map[1][1].getBuilding());
        }
    }

    @Test
    public void testPlaceHouseBuilding() {
        int size = 10;
        Map map = new Map(size);
        map.generate();
        Exploitation explo = new Exploitation();
        map.placeBuilding(explo, 2, 2);

        if(map.canPlaceBuilding(map.map[2][2])){
            assertEquals(explo, map.map[2][2].getBuilding());
        }else{
            assertEquals(null, map.map[2][2].getBuilding());
        }
    }

    @Test
    public void testPlaceFarmBuilding() {
        int size = 10;
        Map map = new Map(size);
        map.generate();
        Farm farm = new Farm();
        map.placeBuilding(farm, 3, 3);
        
        if(map.canPlaceBuilding(map.map[3][3])){
            assertEquals(farm, map.map[3][3].getBuilding());
        }else{
            assertEquals(null, map.map[3][3].getBuilding());
        }
    }
}
