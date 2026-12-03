package main;

import NPCs.Attendant;
import NPCs.BaldMan;
import NPCs.Child;
import NPCs.Driver;
import NPCs.OldMan;
import NPCs.TallMan;
import NPCs.WorriedMan;
import NPCs.YoungWoman;
import NPCs.Cashier;
import items.Bomb;
import items.Keycard;
import items.Magazine;
import items.Wallet;
import items.Menu;

public class World {

	public static Room buildWorld() {
		//Front+storage objects
		Room front = new Room("Front", "This is the front of the train where the operators are seated.");
		Room storage = new Room("Storage", "This is where the passengers suitcases are stored.");
		
		//Car+bathroom objects
		Room car1 = new Room("Car 1", "This is the first passenger car of the train.");
		Room car2 = new Room("Car 2", "This is the second passenger car of the train.");
		Room car3 = new Room("Car 3", "This is the third passenger car of the train.");
		Room broom1 = new Room("Bathroom 1", "This is the place where you go potty. Don't forget to wash your hands!");
		Room broom2 = new Room("Bathroom 2", "This is the place where you go potty. Don't forget to wash your hands!");
		Room broom3 = new Room("Bathroom 3", "This is the place where you go potty. Don't forget to wash your hands!");
		
		//Café object
		Room Café = new Room("The Café",
				"This is where all the refreshments and food are stored for the passengers to buy.");
		
		//Sleeper1 and its cars objects
		Room sleeper1 = new Room("Sleeper Car 1", "This car contains rooms for higher paying customers.");
		Room sleeper1w = new Room("Sleeper Car 1 West Side", "The west side of this car.");
		Room sleeper1e = new Room("Sleeper Car 1 East Side", "The east side of this car.");
		Room room01 = new Room("Room 01", "room.");
		Room room02 = new Room("Room 02", "room.");
		Room room03 = new Room("Room 03", "room.");
		Room room04 = new Room("Room 04", "room.");
		
		//Sleeper2 and its cars objects
		Room sleeper2 = new Room("Sleeper Car 2", "This car contains rooms for higher paying customers.");
		Room sleeper2w = new Room("Sleeper Car 2 West Side", "The west side of this car.");
		Room sleeper2e = new Room("Sleeper Car 2 East Side", "The east side of this car.");
		Room room05 = new Room("Room 05", "room.");
		Room room06 = new Room("Room 06", "room.");
		Room room07 = new Room("Room 07", "room.");
		Room room08 = new Room("Room 08", "room.");
		
		//Observation object
		Room observation = new Room("Observation",
				"This is where you'll get the best view for watching the world around this train");

		// EXITS FOR CARS
		// 0 = east, 1 = west, 2 = north, 3 = south, 4 = up, 5 = down
		
		//Front exit
		front.addExit(storage, 3);

		//Storage exit
		storage.addExit(front, 2);
		storage.addExit(car1, 3);

		//Car exits
		car1.addExit(storage, 2);
			car1.addExit(broom1, 1);
			car1.addExit(car2, 3);
			broom1.addExit(car1, 0);

		car2.addExit(car1, 2);
			car2.addExit(broom2, 1);
			car2.addExit(car3, 3);
			broom2.addExit(car2, 0);

		car3.addExit(car2, 2);
			car3.addExit(broom3, 1);
			car3.addExit(Café, 3);
			broom3.addExit(car3, 0);

		//Café exits
		Café.addExit(car3, 2);
		Café.addExit(sleeper1, 3);

		//Sleeper 1 exits
		sleeper1.addExit(Café, 2);
			sleeper1.addExit(sleeper1w, 1);
				sleeper1w.addExit(room01, 2);
				sleeper1w.addExit(room02, 3);
				sleeper1w.addExit(sleeper1, 0);
				
			sleeper1.addExit(sleeper1e, 0);
				sleeper1e.addExit(room03, 2);
				sleeper1e.addExit(room04, 3);
				sleeper1e.addExit(sleeper1, 1);
			
			room01.addExit(sleeper1w, 3);
			room02.addExit(sleeper1w, 2);
			room03.addExit(sleeper1e, 3);
			room04.addExit(sleeper1e, 2);
		sleeper1.addExit(sleeper2, 3);

		//Sleeper 2 exits
		sleeper2.addExit(sleeper1, 2);
			sleeper2.addExit(sleeper2w, 1);
				sleeper2w.addExit(room05, 2);
				sleeper2w.addExit(room06, 3);
				sleeper2w.addExit(sleeper2, 0);
				
			sleeper2.addExit(sleeper2e, 0);
				sleeper2e.addExit(room07, 2);
				sleeper2e.addExit(room08, 3);
				sleeper2e.addExit(sleeper2, 1);
	
			room05.addExit(sleeper2w, 3);
			room06.addExit(sleeper2w, 2);
			room07.addExit(sleeper2e, 3);
			room08.addExit(sleeper2e, 2);
		sleeper2.addExit(observation, 3);

		//Observation exits
		observation.addExit(sleeper2, 2);
		
			//LOCKED ROOMS
			room01.setLocked(true);
			room02.setLocked(true);
			room03.setLocked(true);
			room04.setLocked(true);
			room05.setLocked(true);
			room06.setLocked(true);
			room07.setLocked(true);
			//room08.setLocked(true);
			front.setLocked(true);
		
		
		//ITEMS
		car1.addItem("magazine", new Magazine());
		broom1.addItem("toiletpaper", new Item("toiletpaper"));
		broom3.addItem("wallet", new Wallet()); 
		storage.addItem("keycard", new Keycard());
		
			//Heavy Objects
			Item seat = new Item("seat");
			seat.setCarry(false);
			car1.addItem("seat", seat);
			
			Item bomb = new Bomb();
			room08.addItem("bomb", bomb);
			bomb.setCarry(false);
			
			Item menu = new Menu();
			Café.addItem("menu", menu);
			menu.setCarry(false);

		
		//NPCS
		front.addNPC("driver", new Driver());
		storage.addNPC("attendant", new Attendant());
		car1.addNPC("child", new Child());
		car2.addNPC("oldman", new OldMan());
		car3.addNPC("youngwoman", new YoungWoman());
		Café.addNPC("cashier", new Cashier());
		//room08.addNPC("deadman", new DeadMan());
		observation.addNPC("worriedman", new WorriedMan());
		observation.addNPC("tallman", new TallMan());
		observation.addNPC("baldman", new BaldMan());
		return car1;
	}
}// end all