package NPCs;
import items.Keycard;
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
		if(!i.getItemName().equals("corndog")||convoNumber!=12){
			Game.items.remove(i);
			say("Wow I was feeling really hungry and I wanted something yummy to eat! "
					+ "How did you know? Thanks anyways mister!");
			convoNumber = 121;
		}else {
			Game.items.remove(i);
			Game.items.add(new Keycard());
			say("Thanks a lot mister! Here, you can have this."
					+ " I found it when I was with my parents and we were putting our "
					+ "suitcases away! I think you should have it because I don't want "
					+ "it and you were really nice to me and you were really kind mister!");
			convoNumber = 122;
		}
	}
	
	
	@Override
	public void talk() {
		switch(convoNumber) {
			case 0:
				talk0();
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
				say("I'm really really hungry! Doya got any food mister?");
				talk1();
				break;
			case 2:
				say("Aw okay.");
				convoNumber = 1;
				break;
			case 3:
				say("Umm I think they're waiting for me at our seats.");
				convoNumber = 2;
				break;
			default:
				say("What didjya sayy?");
		}
	}
	
	public void talk1() {
		String[] s = {
				"No, sorry.",
				"No, but I can get you something. What do you want?",
			};//end array
			int option = getResponse(s);
			switch(option) {
				case 1:
					say("*Cries*");
					convoNumber = 11;
					break;
				case 2:
					say("Can you get me a corndog pretty pleaase?!");
					convoNumber = 12;
					break;
				default:
					say("What didjya sayy?");
			}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 1:
				say("*Cries* I'm really really hungry!");
				break;
			case 2:
				say("Bye bye mister");
				break;
			case 11:
				say("You're so mean!");
				break;
			case 12:
				say("Doya have it yet?!");
				break;
			case 121:
				say("Mister are you a mind reader?");
				break;
			case 122:
				say("Thank you thank you mister!");
				break;
			
		}
	}
}//end all