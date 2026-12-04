package NPCs;

import main.NPC;

public class TallMan extends NPC{
	public TallMan() {
		super("tallman");
	}
	
	@Override
	public void talk() {
		say("No, I don't play basketball!");
		String[] s = {
				"I didn't even say anything...",
				"If I was your height I would've-",
				"I wish I was as tall as you."
			};//end array
			int option = getResponse(s);
			switch(option) {
				case 1:
					say("Oh...");
					break;
				case 2:
					say("No, you wouldn't have made it to the league.");
					break;
				case 3:
					say("Maybe one day little man.");
					break;
				default:
					say("Huh?");
			}
	}
	
	
}//end all
