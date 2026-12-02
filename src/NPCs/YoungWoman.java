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
			case 1:
				break;
			case 2:
				break;
			default:
				break;
		}
	}
	
	public void talkfinal() {
		
	}
}//end all
