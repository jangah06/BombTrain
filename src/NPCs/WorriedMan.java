package NPCs;

import main.Game;
import main.Item;
import main.NPC;
import main.Room;
import main.World;

public class WorriedMan extends NPC{
	private int convoNumber = 0;
	private Room room08;
	public WorriedMan(Room r) {
		super("worriedman");
		room08 = r;
	}
	
	@Override
	public void give(Item i) {
		if(i.getItemName().equals("wallet")) {
			Game.items.remove(i);
			room08.setLocked(false);
			say("Tha- thank you so so much!"
					+ " You didn't use my card right? I'm"
					+ " kinda on a tight budget right now.");
			convoNumber = 2;
		}
		else {
			say("Um thank you, but I really don't need this.");
		}
	}
	
	@Override
	public void talk() {
		switch(convoNumber) {
			case 0:
				talk0();
				break;
			default:
				break;
		}
	}
	
	public void talk0() {
		say("He- hey! Have you, well um, have you seen my wallet?"
				+ "It's just that I kinda lost it and I most definitely"
				+ "need it to travel. Well, um, have you?");
		String[] s = {
			"No sir sorry.",
			"No, but what does it look like?",
			"No, but maybe you left it by the suitcases."
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Wha- uh, um, thank you anyways!");
				convoNumber = 3;
				break;
			case 2:
				say("It's brown, and thin, and very, very clean,"
						+ " and it's got everything I need, and I"
						+ " can't go on without it! Please please "
						+ "please bring it to me if you find it!");
				talk1();
				break;
			case 3:
				say("Wait, wait maybe you're right! "
						+ "Thank you, thank you! Well, um, "
						+ "I'll go search for it. Thank you so "
						+ "much!");
				convoNumber = 4;
				break;
			default:
				say("Um, sorry, could you repeat that again, "
						+ "maybe,if you don't mind?");
		}
	}
	
	public void talk1() {
		String[] s = {
			"Uhh...I never said I would look for it...",
			"I gotcha! I'll find it and then you won't have anything to"
			+ " worry about. Won't that be great?"
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Wha- oh, um, I guess you're right. I've just "
						+ "commanded you to help me haven't I?");
				convoNumber = 11;
				break;
			case 2:
				say("Ye- yes that would be great!");
				convoNumber = 12;
				break;
			default:
				say("Um, sorry, could you repeat that again, "
						+ "maybe,if you don't mind?");
		}
	}
	
	public void talk2() {
		String[] s = {
				"Not sure. Maybe you've lost that too?",
				"Oh, I took it to buy some food. I hope you don't mind."
			};//end array
			int option = getResponse(s);
			switch(option) {
				case 1:
					say("Oh nooo!");
					convoNumber = 21;
					break;
				case 2:
					say("Well, I guess that's alright.");
					convoNumber = 22;
					break;
				default:
					say("Um, sorry, could you repeat that again, "
							+ "maybe,if you don't mind?");
			}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 11:
				say("Sorry about that. I messed up huh?");
				break;
			case 12:
				say("Um, well I don't mean to rush you, "
						+ "but have you found it yet?");
				break;
			case 2:
				say("Wait where is my card?");
				talk2();
				break;
			case 21:
				say("Not againn!");
				break;
			case 22:
				say("Thanks anyway!");
				break;
			case 3:
				say("Sorry I ever bothered you.");
				break;
			case 4:
				say("Thank you thank you thank you!");
				break;
		}
	}
}//end all
