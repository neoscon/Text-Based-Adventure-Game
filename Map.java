import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Map {

	public Map() {}
	
	public static void goMap(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You come outside to an abandoned village surrounded by hills and mountains.\n"
				+ "There is a map on the floor.\n"
				+ "There is a park to the East of the village.\n"
				+ "There is a hospital along with a construction site to the North.\n"
				+ "There are houses to the West along with a giant gate.\n"
				+ "The gate seems to be the only way outside of the village.\n"
				+ "You must adventure around the village.");
		choice1.setText("East");
		choice2.setText("North");
		choice3.setText("West");
	}
	
	public static void goEastPark(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3, boolean item) {
		textbox.setText("You are at the Park.\n"
				+ "You see an empty playground and swings.\n"
				+ "The park is very green and fertile.\n"
				+ "You hear birds chirping but none seem to be in sight.\n"
				+ "There is a huge hill above the park.\n"
				+ "There is a fenced off cave on the hill.\n"
				+ "This place may be hiding something.");
		if(item)
			choice1.setText("Visit Cave");
		else
			choice1.setText("Search the Park");
		
		choice2.setText("Read Emergency Notice");
		choice3.setText("Go Back");	
	}

	public static void goCave(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You go into the cave. \n"
				+ "It's dark but there is enough light for you to see. \n"
				+ "You go further into the cave and find out that \n"
				+ "the cave hasn't gone any darker. \n"
				+ "You start to question where all this extra light \n"
				+ "is coming from as you walk deeper. \n"
				+ "You now find a fork in the cave. \n"
				+ "Both sides have a orb of light shining through, \n"
				+ "hence why the inside of the cave was so visible. \n"
				+ "You must choose a path.");
		choice1.setText("LEFT");
		choice2.setText("RIGHT");
		choice3.setText("LEAVE");
	}

	
	public static void goNorth(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You are at the North of the Village.\n"
				+ "You see multiple abandoned buildings.\n"
				+ "There is a hospital with broken windows on the left.\n"
				+ "There is a construction site on the right.\n"
				+ "It's very cloudy. The smell of humidity is \n"
				+ "taking over the place. It might rain soon. \n"
				+ "I need to find what I can quickly.");
		choice1.setText("Go to the Hospital");
		choice2.setText("Go to the Site");
		choice3.setText("Go Back");
	}
	
	public static void goHospital(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You are at the Hospital. \n"
				+ "There is broken glass on the floor. \n"
				+ "The main door is boarded with planks and nails. \n"
				+ "It looks like it can be opened by some crow-looking bars... \n"
				+ "Get it? \n.\n.\n.\n.\n.\n.\n.\n.\n.\n"
				+ "(a crowbar)");
		choice1.setText("Check Hospital");
		choice2.setText("Open Door");
		choice3.setText("Go Back");
	}
	
	public static void goConstructionSite(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You are at the Construction Site. \n"
				+ "The unfinished building seems to be very loose. \n"
				+ "It may fall any moment now. \n"
				+ "There is a letter on the ground. \n"
				+ "It seems to be from a mining company. \n"
				+ "There is also a toolbox next to the letter.\n");
		choice1.setText("Loot Toolbox");
		choice2.setText("Read Letter");
		choice3.setText("Go Back");
	}
	
	public static void goHospitalIn(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You barely manage to open the door. \n"
				+ "You are very tired. \n"
				+ "You start to question your fitness and wellbeing. \n"
				+ "It may be a great time to get some hydration. \n"
				+ "Anyways, the hospital is empty. \n"
				+ "There is a front desk along with a door behind it.");
		choice1.setText("Search Front Desk");
		choice2.setText("Open Door");
		choice3.setText("Go Outside");
	}
	
	public static void goWest(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You arrive at the West side of the Village. \n"
				+ "You feel a light cool breeze flowing in the wind. \n"
				+ "There are multiple houses at this place. \n"
				+ "However one of the houses stands out. \n"
				+ "It's the largest and cleanest one of them all. \n"
				+ "The village front gate is infront of you. \n"
				+ "It is only a matter of time til you get there. \n"
				+ "You can sense your freedom nearby. \n"
				+ "Only a little bit more to go.");
		choice1.setText("Go to House 1");
		choice2.setText("Go to Front Gate");
		choice3.setText("Go Back");
	}
	
	public static void goHouse1(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("You open the front door of the house. \n"
				+ "You hear footsteps upstairs."
				+ "Despite how clean and huge the house looked from the outside, \n"
				+ "the interior does not seem to match the house at all. \n"
				+ "The smell of spoiled food and drinks is taking over the house. \n"
				+ "The lights do not seem to turn on either. \n"
				+ "There is a letter at the living room. \n"
				+ "The bedroom seems to be upstairs.");
		choice1.setText("Go to Bedroom");
		choice2.setText("Read Letter");
		choice3.setText("GO BACK");
	}
	
	
	
	public static void goEnding(JTextArea textbox, JButton choice1, JButton choice2, JButton choice3) {
		textbox.setText("");
		choice1.setText("");
		choice2.setText("");
		choice3.setText("");
		JOptionPane.showMessageDialog(null, "The End.");
		System.exit(0);
	}
}