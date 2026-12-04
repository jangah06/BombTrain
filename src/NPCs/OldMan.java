package NPCs;

import main.NPC;

public class OldMan extends NPC{
	int convoNumber = 0;
	public OldMan() {
		super("oldman");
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
		say("Yeah, whaddya want?");
		String[] s = {
			"Where are you headed to?",
			"Can I have some money?",
			"Oh, sorry. I didn't mean to bother you."
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Too see my family. My sweet granddaughter and grandson "
						+ "have been asking their parents to see me, so I figured I'd just "
						+ "come visit them.");
				convoNumber = 1;
				break;
			case 2:
				say("No! Young man you won't get anywhere asking for handouts like that!");
				convoNumber = 2;
				break;
			case 3:
				say("*Grumbles*");
				convoNumber = 3;
				break;
			default:
				say("What? I can't hear you!");
		}
	}
	
	public void talk1() {
		say("Do you have any family son?");
		String[] s = {
			"Nah. I'm all alone...",
			"Yeah, my beautiful wife and kids!",
			"Yeah. It's just my parents though."
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Oh...");
				convoNumber = 11;
				break;
			case 2:
				say("Well that's lovely!");
				convoNumber = 12;
				break;
			case 3:
				say("I haven't spoken to mine in a long time!");
				convoNumber = 13;
				break;
			default:
				say("What? I can't hear you!");
		}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 2:
				say("I don't have anything for you.");
				break;
			case 3:
				say("Don't you have somewhere to be?");
				break;
			case 11:
				say("Listen young man, if you need anything while "
						+ "you're here, just talk to me and I'll "
						+ "sit, and I'll listen.");
				break;
			case 12:
				say("Good for you!");
				break;
			case 13:
				say("Cherish them, you don't know when you'll "
						+ "last see them.");
				break;
		}
	}
}//end all
