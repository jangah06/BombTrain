package items;

import main.Game;
import main.Item;

public class Magazine extends Item {
	public Magazine() {
		super("magazine");
	}

	@Override
	public void read() {
		Game.print("You flip to a random page and read this:\n"
				+ "Some say the world will end in fire,\r\n"
				+ "Some say in ice.\r\n"
				+ "From what I’ve tasted of desire\r\n"
				+ "I hold with those who favor fire.\r\n"
				+ "But if it had to perish twice,\r\n"
				+ "I think I know enough of hate\r\n"
				+ "To say that for destruction ice\r\n"
				+ "Is also great\r\n"
				+ "And would suffice.");
	}
}