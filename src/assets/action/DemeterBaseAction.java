package assets.action;

import core.Player;
import region.Map;
import region.Tile;
import region.building.Building;
import region.building.Farm;
import utils.ChoiceControl;

public class DemeterBaseAction extends Action{
	private Map map;
	private String placedMessage = "the building was placed";
	private String errorMessage = "you can't build the building";

	public DemeterBaseAction(Player pPlayer, Map map){
		super(pPlayer);
		this.map = map;
	}

	/**
	 * @see Action#run()
	 */
	public void run(){
		Tile tile = chooseTile();
		if (!this.map.canPlaceBuilding(tile)) return;
		Building farm = new Farm(this.player);
		build(farm,tile);
	}

	/**
	 * manage the choice of tile of the player
	 * @return the tile choosen
	 */
	private Tile chooseTile(){
		int xPos = ChoiceControl.inputControl( 0, this.map.length-1,  "witch tile to choose ? x : ");
		int yPos = ChoiceControl.inputControl( 0, this.map.width-1,  "witch tile to choose ? y : ");
		return this.map.getTile(xPos,yPos);
	}

	/**
	 * Add the building to the game with the player's ownership
	 * @param building the building choosen
	 * @param tile the tile choosen
	 */
	private void build(Building building, Tile tile){
		System.out.println(placedMessage);
		this.player.addBuilding(building);
		tile.setBuilding(building);
	}

}
