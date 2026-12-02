package NPCs;
import main.Game;
import main.Item;
import main.NPC;

public class Cashier extends NPC{
	private boolean given = false;
	private int convoNumber = 0;
	private int buy=0;

	public Cashier() {
		super("cashier");
	}
	
	@Override
	public void give(Item i) {
		if(i.getItemName().equals("debitcard")) {
			switch(buy) {
				case 1:
					if(!given) {
						Game.items.add(new Item("corndog"));
						given = true;
						say("Here's your corndog dude.");
						convoNumber = 11;
					}else {
						say("There's no more corndogs man.");
					}
					break;
				case 2:
					say("Alright, here you go.");
					Game.items.add(new Item("cheeseburger"));
					convoNumber = 12;
					break;
				case 3:
					say("Alright, here you go.");
					Game.items.add(new Item("doritos"));
					convoNumber = 12;
					break;
				case 4:
					say("Alright, here you go.");
					Game.items.add(new Item("chickensandwich"));
					convoNumber = 12;
					break;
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
				talk1();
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
				+ "I dunno...");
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
				convoNumber = 1;
				break;
			case 2:
				say("Uhh...I've never seen anyone buy any of these corndogs. "
						+ "I can't give it to you for free, but"
						+ "I'll let you buy it for $0.01");
				buy=1;
				break;
			case 3:
				say("Yeah, I am. And on top of that, "
						+ "I gotta work this whole trip!");
				talk2();
				break;
			default:
				say("Whaa?");
		}
	}
	
	public void talk1() {
		say("Have you made your mind yet?");
		String[] s = {
			"Yeah, I'll get a cheeseburger.",
			"Yeah, I'll get one bag of red Doritos.",
			"Yeah, I'll get a chicken sandwich."
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				buy=2;
				say("Welp, that'll be $8.00");
				break;
			case 2:
				buy=3;
				say("Welp, that'll be $3.00");
				break;
			case 3:
				buy=4;
				say("Welp, that'll be $8.50");
				break;
			default:
				say("Whaa?");
		}
	}
	
	public void talk2() {
		say("Where are we going anyways?");
		String[] s = {
			"To Las Vegas.",
			"To San Antonio.",
			"To Atlanta"
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Philly to Boston huh?");
				convoNumber = 14;
				break;
			case 2:
				say("Philly to Pitsburgh huh?");
				convoNumber = 15;
				break;
			case 3:
				say("Philly to Atlanta huh?");
				convoNumber = 13;
				break;
			default:
				say("Whaa?");
		}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 11:
				say("Yeah yeah you're welcome.");
				break;
			case 12:
				say("Thank you, come again.");
				break;
			case 13:
				say("I'm glad this isn't nonstop.");
				break;
			case 14:
				say("I hate boston. The people there are mean.");
				break;
			case 15:
				say("Is there, like, anything to do there?.");
				break;
		}
	}
}//end all
