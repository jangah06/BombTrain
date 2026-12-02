package items;

import main.Game;
import main.Item;

public class Wallet extends Item{

	private boolean usedWall;
	public Wallet() {
		super("wallet");
		usedWall = false;
	}
	
	@Override
	public void open() {
		if(usedWall) {
			Game.print("You open the wallet, but find nothing worth taking.");
		}
		else {
			Game.items.add(new Item("debitcard"));
			usedWall = true;
			Game.print("You open the wallet and find the owner's debit card."
					+ " You hope they don't mind the splurge you're planning.");
		}
	}
}
