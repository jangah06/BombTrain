package NPCs;
import main.Item;
import main.NPC;
import main.Game;

public class YoungWoman extends NPC{
	private int convoNumber = 0;
	public YoungWoman() {
		super("youngwoman");
	}
	
	@Override
	public void talk(){
		switch(convoNumber) {
			case 0:
				break;
			default:
				talkfinal();
				break;
		}
	}
	
	public void talk1() {
		say("Yeah?");
		String[] s = {
			"I didn't mean to interupt you, but you're like really "
			+ "pretty. What's your name?",
			"Where are you headed to?",
			"I know you don't work here, but do you know where"
			+ " the observatory is?"
		};//end array
		int option = getResponse(s);
		switch(option) {
			case 1:
				say("Laura, you're kinda cute too.");
				convoNumber = 1;
				talkfinal();
				break;
			case 2:
				say("A job interview.");
				convoNumber = 2;
				break;
			case 3:
				say("Uhh I think it's like the last car of the train, so "
						+ "southwards.");
				convoNumber = 3;
				break;
			default:
				say("Wait say that again.");
		}
	}
	
	public void talkfinal() {
		switch(convoNumber) {
			case 1:
				say("My phone is in my suitcase, but here, "
						+ "take this, it's my phone number.");
				Game.items.add(new Item("phonenumber"));
				break;
			case 2:
				say("Wish me luck!");
			case 3:
				say("Hope you have a good time down there!");
		}
	}
}//end all
