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
//		if (Game.getLocation().getRname().equals("Car 1")) {
//			if (used) {
//				Game.print("The bathroom is already unlocked!");
//			} else {
//				Game.getLocation().getExit(1).setLocked(false);
//				used = true;
//				Game.print("Finally I can use the bathroom!");
//			}
//		} else
//			Game.print("The magazine doesn't seem to work for this.");
//	}
}// end all