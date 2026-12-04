package NPCs;

import main.NPC;

public class BaldMan extends NPC{
	public BaldMan() {
		super("baldman");
	}
	@Override
	public void talk() {
		say("Yeah, yeah let me have some quiet time, okay?");
	}
}
