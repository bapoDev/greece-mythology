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
            assertEquals(port, map.buildingMap[1][1]);
        }else{
            assertEquals(null,  map.buildingMap[1][1]);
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
            assertEquals(explo, map.buildingMap[2][2]);
        }else{
            assertEquals(null, map.buildingMap[2][2]);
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
            assertEquals(farm, map.buildingMap[3][3]);
        }else{
            assertEquals(null, map.buildingMap[3][3]);
        }
    }
}
