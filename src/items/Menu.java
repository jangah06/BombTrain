package items;
import main.Game;
import main.Item;

public class Menu extends Item{
	public Menu() {
		super("menu");
	}
	
	@Override
	public void read() {
		Game.print("Dogs:\n"
				+ "Hotdog - $5.50\n"
				+ "Corndog - $6.00\n"
				+ "Chilidog - $6.50");
		Game.print("Burgers:\n"
				+ "Hamburger - $7.50\n"
				+ "Cheeseburger - $8.00\n"
				+ "Baconburger - $9.00");
		Game.print("Sandwiches:\n"
				+ "Turkey - $9.00\n"
				+ "Ham - $9.00\n"
				+ "Chicken - $8.50");
		Game.print("Sides:\n"
				+ "Fries - $4.00\n"
				+ "Assorted Chips - $3.00\n"
				+ "Salad - $9.00\n"
				+ "Protein Bar - $3.75");
		Game.print("Drinks:\n"
				+ "Assorted Soda - $3.00\n"
				+ "Lemonade - $3.50\n"
				+ "Iced Tea - $3.50\n"
				+ "Assorted Juices - $3.00");
	}
}
