package NPCs;
import main.Game;
import main.Item;
import main.NPC;

public class Cashier extends NPC{
	private boolean given = false;
	private int convoNumber = 0;

	public Cashier() {
		super("cashier");
	}
	
	@Override
	public void give(Item i) {
		if(i.getItemName().equals("debitcard")) {
			if(!given) {
				Game.items.add(new Item("corndog"));
				given = true;
				say("Here's your corndog dude.");
			}else {
				say("Dude...I already told you, you bought the last corndog!"
						+ "There's no more.");
			}
		}
		else
			say("Uhh you can't pay with this. "
					+ "And, no, I don't want it.");
	}
	
	@Override
	public void talk() {
		switch(convoNumber) {
			case 0:
				talk0();
				break;
			case 1:
				
				break;
			case 2:
				
				break;
			default:
				talkfinal();
				break;
		}
	}
	
	public void talk0() {
		say("Hey. Welcome to the Caf. "
				+ "That's short for Café (*tired laugh*), which "
				+ "I guess might also be short for cafeteria, "
				+ "I dunno.");
		String[] s = {
			"Hey, what do you recommend me to get?"
			+ " I haven't had any food since yesterday, so I "
			+ "need something really really good!",
			"Do ya have anything that's free?",
			"You look tired. When's your shift over?"
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Uhh I couldn't tell you. I don't even "
						+ "get any of this stuff for free.");
				break;
			case 2:
				say("Uhh ");
				break;
			case 3:
				say("");
				break;
			default:
				say("");
		}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 11:
				
				break;
		}
	}
}//end all
