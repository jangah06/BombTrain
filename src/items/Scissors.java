package items;

import main.Game;
import main.Item;

public class Scissors extends Item{
	private boolean used = false;
	public Scissors() {
		super("scissors");
	}
	
//	@Override
//	public void use() {
//		if (Game.getLocation().getRname().equals("Room 08")) {
//			
//		}
//		else
//			Game.print("You decide scissors shouldn't be used in this room.");
//	}
}// end all