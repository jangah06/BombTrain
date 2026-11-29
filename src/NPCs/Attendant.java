package NPCs;
import items.Suitcase;
import main.Game;
import main.Item;
import main.NPC;

public class Attendant extends NPC{
	int convoNumber = 0;
	private boolean given = false;
	public Attendant() {
		super("attendant");
	}
	
	@Override
	public void give(Item i) {
		if(i.getItemName().equals("ticket")) {
			if(!given) {
				Item suitcase = new Suitcase();
				Game.getLocation().addItem("suitcase", suitcase);
				Game.items.add(suitcase);
				Game.getLocation().removeItem("suitcase");
				given = true;
				say("Alright sir, here's your suitcase.");
			}else {
				say("Yes sir, here's your suitcase.\n");
				Game.print("You open your suitcase. "
				+ "You see the shirts and pants you packed, "
				+ "as well as the pairs of shoes and the flip-flops you squeezed in. "
				+ "You don't need anything in it, so you give it back to the attendant.\n");
				say("Yes sir, I can put that away for you!");
			}
		}
		
		else if(i.getItemName().equals("suitcase")) {
			Game.items.remove(i);
			say("Yes sir, I can put that away for you!");
		}
		
		else
			say("Sorry sir, but I can't do anything with this.");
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
		say("Hi there! How can I help you?");
		String[] s = {
			"Have you seen any strange individual around here?",
			"Do you know where I can go to buy some food?",
			"Can you give me my suitcase please?"
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("No. Why, is there something going on?");
				talk1();
				break;
			case 2:
				say("Why yes sir I do! The Kitchen is 4 cars south of here!");
				break;
			case 3:
				if(!given) {
					say("Why yes sir, but you'll have to show me your ticket first.");
					break;
				}else {
					say("Yes sir, here's your suitcase.\n");
					Game.print("You open your suitcase. "
					+ "You see the shirts and pants you packed, "
					+ "as well as the pairs of shoes and the flip-flops you squeezed in. "
					+ "You don't need anything in it, so you give it back to the attendant.\n");
					say("Yes sir, I can put that away for you!");
					break;
				}
			default:
				say("Come again?");
		}
	}
	
	public void talk1() {
		String[] s = {
			"I guess what I meant to say was, have you seen a man wearing "
			+ "a brown leather jacket? There's something I needed to ask him.",
			"Nevermind, I'm sorry I bothered you.",
			"I don't know. I just have a hunch I guess."
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Well I do remember speaking to a man matching that description. "
						+ "We spoke for a bit and before he left, "
						+ "he told me he was heading to the Observatory.");
				convoNumber = 10;
				break;
			case 2:
				say("Wait! Before you go, me and my collegues have been asking "
						+ "everyone this question: do you like waffles or pancakes more?");
				talk2();
				break;
			case 3:
				say("Now you're scaring me!");
				convoNumber = 11;
				break;
			default:
				say("Come again?");
		}
	}
	
	public void talk2() {
		String[] s = {
			"Definitely pancakes!",
			"Definitely waffles!",
			"Uhh I don't know."
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Another vote for pancakes huh? I would agree with you, "
						+ "but the fact that waffles are superior stops me from doing that!");
				convoNumber = 12;
				break;
			case 2:
				say("My waffle brother! You made the right decision.");
				convoNumber = 13;
				break;
			case 3:
				say("Ah come on! You're no fun!");
				convoNumber = 14;
				break;
			default:
				say("Come again?");
		}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 10:
				say("I hope you were able to find him!");
				convoNumber = 0;
				break;
			case 11:
				say("I have the shivers 'cause of you.");
				convoNumber = 0;
				break;
			case 12:
				say("Come now, join the light side, and be freed "
						+ "from the darkness that is the love for pancakes!");
				convoNumber = 0;
				break;
			case 13:
				say("Great minds think alike.");
				convoNumber = 0;
				break;
			case 14:
				say("Party pooper.");
				convoNumber = 0;
				break;
		}
	}
}//end all