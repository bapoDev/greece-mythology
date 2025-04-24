package region;

import assets.Biomes;
import region.building.Building;

import static utils.StringStyling.stringify;

/**
 * class for Tile
 */
public class Tile {
	// the biome of the tile
	private Biomes biome;
	// the building of the tile, null if none
	private Building building;
	// the x position of the tile
	public final int posX;
	// the y position of the tile
	public final int posY;

	/**
	 * Constructor for a tile
	 *
	 * @param biome the biome of the tile
	 * @param posX  the x position of the tile
	 * @param posY  the y position of the tile
	 */
	public Tile(Biomes biome, int posX, int posY) {
		this.biome = biome;
		this.posX = posX;
		this.posY = posY;
	}

	/**
	 * gets the biome
	 *
	 * @return the biome
	 */
	public Biomes getBiome() {
		return biome;
	}

	/**
	 * sets the biome
	 *
	 * @param biome the biome
	 */
	public void setBiome(Biomes biome) {
		this.biome = biome;
	}

	/**
	 * sets the building
	 *
	 * @param building the building
	 */
	public void setBuilding(Building building) {
		this.building = building;
	}

	/**
	 * returns a nicely colored string
	 *
	 * @return the nicely colored string
	 */
	public String toString() {
		if (this.building != null) {
			String finalString = String.valueOf(this.building.getOwner().getName().charAt(0)).concat(this.building.toMapIcon());
			return stringify(finalString, biome.color.bg, 30);
		}
		return stringify("  ", biome.color.bg, 30);
	}

	/**
	 * returns the building
	 *
	 * @return the building
	 */
	public Building getBuilding() {
		return this.building;
	}

}
