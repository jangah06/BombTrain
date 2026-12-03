package items;

import javax.swing.JOptionPane;
import main.Game;
import main.Item;

public class Scissors extends Item{
	public Scissors() {
		super("scissors");
	}
	
	public int getResponse(String[] s) {
		for(int i=0;i<s.length;i++) {
			Game.print((i+1)+") "+s[i]);
		}
		String input = JOptionPane.showInputDialog(null, "Dialogue Option: ");
		int num = Integer.parseInt(input);
		return num;
	}
	
	@Override
	public void use() {
		if (Game.getLocation().getRname().equals("Room 08")) {
			Game.print("You get ready to cut whatever is powering"
					+ " the bomb, but you see three wires: "
					+ "a rugged red wire, a shiny blue wire"
					+ ", and a short green wire. Which wire will you cut?");
			String[] s = {
					"Red",
					"Blue",
					"Green"
				};//end array
				int option = getResponse(s);
				switch(option) {
					case 1:
						Game.print("You decide to cut the red wire...\n"
								+ "The train explodes killing everyone.");
						throw new RuntimeException("You died...");
					case 2:
						Game.print("You decide to cut the blue wire...\n"
								+ "The train explodes killing everyone.");
						throw new RuntimeException("You died...");
					case 3:
						Game.print("You decide to cut the green wire...\n"
								+ "You give a big sigh, and realize "
								+ "that you'll live to see another day.");
						throw new RuntimeException("You saved everyone!");
					default:
						Game.print("You panic and decide to "
								+ "think your options through.");
						break;
				}
		}
		else
			Game.print("You decide scissors shouldn't be used in this room.");
	}//end use
}// end all