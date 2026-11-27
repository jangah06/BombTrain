package items;

import main.Game;
import main.Item;

public class Suitcase extends Item{
	private boolean opened = false;
	private boolean closed = true;
	public Suitcase() {
		super("suitcase");
	}
	
	@Override
	public void open() {
		if(opened) {
			Game.print("Your suitcase is already open.");
		}
		else if(!opened) {
			if(Game.findItem("toiletrybag")==null){
				Game.getLocation().addItem("toiletrybag", new ToiletryBag());
				opened = true;
				closed = false;
				Game.print("You open your suitcase. "
						+ "You see the shirts and pants you packed, "
						+ "as well as the pairs of shoes and the flip-flops you squeezed in. "
						+ "There's also your toiletry bag.");
			}
			else
				Game.print("You open your suitcase. "
						+ "You see the shirts and pants you packed, "
						+ "as well as the pairs of shoes and the flip-flops you squeezed in.");
				opened = true;
				closed = false;
		}
	}
	
	@Override
	public void close() {
		if(closed) 
			Game.print("You suitcase is already closed.");
		else {
			closed = true;
			opened = false;
			Game.print("You close your suitcase.");
			}
		}	
}//end all