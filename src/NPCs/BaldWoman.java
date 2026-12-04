package NPCs;

import main.NPC;

public class BaldWoman extends NPC{
	public BaldWoman() {
		super("baldman");
	}
	@Override
	public void talk() {
		say("Yeah, yeah let me have some quiet time, okay?");
	}
}
