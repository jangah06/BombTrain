package NPCs;
import main.Game;
import main.Item;
import main.NPC;

public class Child extends NPC{
	int convoNumber = 0;
	public Child() {
		super("child");
	}
	
	@Override
	public void give(Item i) {
		if(!i.getItemName().equals("skittles"))
			say("Noo! I don't want that!");
		
		else if(convoNumber!=1) {
			Game.items.remove(i);
			say("Wow I was feeling really hungry and I wanted something yummy to eat! "
					+ "How did you know? Thanks anyways mister!");
			convoNumber = 11;
		}
			
		else {
			Game.items.remove(i);
			say(".");
			convoNumber = 11;
		}
	}
	
	
	@Override
	public void talk() {
		switch(convoNumber) {
			case 0:
				talk0();
				break;
			case 1:
				talk1();
				break;
			default:
				talkfinal();
		}
	}
	
	public void talk0() {
		say("Mister, mister help me!");
		String[] s = {
			"What's going on little one?",
			"Sorry, but I have somewhere to be.",
			"Where are your parents at?"
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("");
				break;
			case 2:
				say("Aw okay.");
				break;
			case 3:
				say("Umm I think they're waiting for me at our seats.");
				break;
			default:
				say("What didjya sayy?");
		}
	}
	
	public void talk1() {
		
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 2:
				
				break;
		}
	}
}//end all