package region;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import assets.Biomes;
import region.building.Farm;


public class MapTest {

    @Test
    public void testMapInitialization() {
        int size = 10;
        Map map = new Map(size);
        assertEquals(size, map.size);
    }

    @Test
    public void testMapGeneration() {
        int size = 10;
        Map map = new Map(size);
        map.generate();
        Tile[][] generatedMap = map.map;
        assertNotNull(generatedMap);
        assertEquals(size, generatedMap.length);
        assertEquals(size, generatedMap[0].length);
    }

    @Test
    public void testWaterTilesAfterGeneration() {
        int size = 10;
        Map map = new Map(size);
        map.generate();
        Tile[][] generatedMap = map.map;
        int waterTiles = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (generatedMap[i][j].getBiome() == Biomes.OCEAN) {
                    waterTiles++;
                }
            }
        }
        int totalTiles = size * size;
        int minWaterTiles = (int) (totalTiles * 2 / 3.0);
        assertTrue(waterTiles >= minWaterTiles);
    }

    @Test
    public void testPlaceBuilding() {
        int size = 10;
        Map map = new Map(size);
        map.generate();
        Tile[][] generatedMap = map.map;
        int x = 0, y = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (generatedMap[i][j].getBiome() != Biomes.OCEAN) {
                    map.placeBuilding(new Farm(), i, j);
                    x = i;
                    y = j;
                    break;
                }
            }
        }
        assertInstanceOf(Farm.class, generatedMap[x][y].getBuilding());
    }
}

