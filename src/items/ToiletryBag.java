package items;

import main.Game;
import main.Item;

public class ToiletryBag extends Item{
	private boolean opened = false;
	private boolean closed = true;
	public ToiletryBag() {
		super("toiletrybag");
	}
	
	@Override
	public void open() {
		if(opened) {
			Game.print("The bag is already open.");
		}
		else if(!opened) {
			if(Game.findItem("scissors")==null){
				Item scissors = new Scissors();
				Game.getLocation().addItem("scissors", scissors);
				Game.items.add(scissors);
				Game.getLocation().removeItem("scissors");
				opened = true;
				closed = false;
				Game.print("You open the toiletry bag and see your deodarant, your shaver, "
						+ "your scissors, your wash cloth, and your toothbrush and toothpaste. "
						+ "You take the scissors just in case you need them.");
			}
			else
				Game.print("You open the toiletry bag and see your deodarant, your shaver, "
						+ "your wash cloth, and your toothbrush and toothpaste.");
				opened = true;
				closed = false;
		}
	}
	
	@Override
	public void close() {
		if(closed) 
			Game.print("The bag is already closed.");
		else {
			closed = true;
			opened = false;
			Game.print("You close the toiletry bag.");
			}
		}	
}//end all