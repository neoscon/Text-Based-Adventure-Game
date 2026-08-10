import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Game implements ActionListener {
	private JFrame frame;
	private JLabel health_label;
	private JTextArea textbox;
	private JButton choice1, choice2, choice3, inventory;

	private Player player = new Player();
	private int place = 0;
	private int num  = (int)(Math.random() * 9000) + 1000;
	private boolean[] looted = {false,false,false,false,false};
	private int used_item;
	private String password = "Ayushdagoat";
	private boolean ghoul = true;
	//place 0 spawn point house
	// if place is 1, that's the map
	//if place is 2, that's the park
	//if place is 3, north
	//place 4 hospital
	//place 5 construction site
	// place 6 west
	// place 7, house 1
	//place 9 cave
	//place 11 inside hospital
	//place 20 ending
	
	public Game() {play();}
	
	public void play() {
		frame = new JFrame("Escape The Village");
		frame.setSize(600,600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(null);
		
		health_label = new JLabel("Health:" + player.getHealth());
		health_label.setBounds(5,540,70,20);
		
		textbox = new JTextArea();
		textbox.setEditable(false);
		textbox.setLineWrap(true);
		
		textbox.setText("You wake up in an abandoned house."
				+ "\nThere is no one else in the house."
				+ "\nThe house may have valuables."
				+ "\nYou see a journal on the table."
				+ "\nHowever the place gives off an eerie mood."
				+ "\nYou need to leave.");
		textbox.setBounds(0,0,600,300);
		
		choice1 = new JButton();
		choice1.setText("Loot the House");
		choice1.addActionListener(this);
		choice1.setBounds(0,400,150,50);
		
		choice2 = new JButton();
		choice2.setText("Read the Journal");
		choice2.addActionListener(this);
		choice2.setBounds(170,400,150,50);
		
		choice3 = new JButton();
		choice3.setText("Leave the House");
		choice3.addActionListener(this);
		choice3.setBounds(340,400,150,50);
		
		inventory = new JButton();
		inventory.setText("Check Inventory");
		inventory.addActionListener(this);
		inventory.setBounds(380,530,200,30);
		
		frame.add(health_label);
		frame.add(textbox);
		frame.add(choice1);
		frame.add(choice2);
		frame.add(choice3);
		frame.add(inventory);
		frame.setVisible(true);	
	}
	
	public static void main(String[] args) {
		Game system = new Game();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		//button 1
		if(e.getSource() == choice1) {
			
			if(place == 0) {
				if(!looted[0]) {
					JOptionPane.showMessageDialog(frame,"You find medicine and water.");
					looted[0] = true;
					player.addItem("medicine");
					player.addItem("water");
				} else
					JOptionPane.showMessageDialog(frame,"There is nothing else useful.");
			
			} else if(place == 1) {
				Map.goEastPark(textbox, choice1, choice2, choice3, player.hasItem("paper clips"));
				place = 2;
			
			} else if(place == 2) {	
				if(!player.hasItem("paper clips")) {	
					if(!looted[1]) {
						JOptionPane.showMessageDialog(frame,"You find dead rotting squirrels. \n"
								+ "There is nothing useful here.");
						looted[1] = true;
					} else
						JOptionPane.showMessageDialog(frame,"Nothing to loot...");	
				} else {
					Map.goCave(textbox, choice1, choice2, choice3);
					place = 9;
				}
			} else if(place == 3) {
				Map.goHospital(textbox, choice1, choice2, choice3);
				place = 4;
			
			} else if(place == 4) {
				JOptionPane.showMessageDialog(frame, "Looks like a hospital... \n"
						+ "Perhaps you may get more details by going inside.");
			
			} else if(place == 5) {
				if(!looted[2]) {
					JOptionPane.showMessageDialog(frame, "You find a crowbar. This might be useful...");
					player.addItem("crowbar");
					looted[2] = true;
				} else {
					JOptionPane.showMessageDialog(frame,"There is nothing else to take. \n"
							+ "The toolbox is empty.");
				}
			
			} else if(place == 6) {
				if(player.hasItem("house key 1")) {
					Map.goHouse1(textbox, choice1, choice2, choice3);
					place = 7;
				} else
					JOptionPane.showMessageDialog(frame, "You need a key");
			} else if(place == 7) {
				JOptionPane.showMessageDialog(frame, "The bedroom is dark and eerie."
						+ "The windows are broken with shards of \n"
						+ "glasses of it on the floor. These are the same \n"
						+ "windows you saw from the outside which appeared \n"
						+ "shiny clean. There is a closest door half open. \n"
						+ "You feel like you're being watched. \n"
						+ "You hesitate for a moment but as soon as you turn \n"
						+ "to leave the house, the closet door bursts open. \n"
						+ "You had no time to escape, and a mysterious figure stabs \n"
						+ "you from the back. You died.");
				Map.goEnding(textbox, choice1, choice2, choice3);
				place = 20;
				
			} else if(place == 9) {
				int choice = JOptionPane.showConfirmDialog(frame,"Are you sure?");
				if(choice == 0) {
					JOptionPane.showMessageDialog(frame, "You go to the left. \n"
							+ "As you walk, the light starts to get brighter \n"
							+ "and larger. You arrive at the end and see a beautiful \n"
							+ "scenery from a hill. There are mountains ranging from \n"
							+ "as far as you can see. There is still land to cover \n"
							+ "before you find another civilizatoin. Hopefully, \n"
							+ "a civilization that is normal.");
					JOptionPane.showMessageDialog(frame,"You continue onward, not \n"
							+ "worrying about what's behind you. You leave the village.");
					Map.goEnding(textbox, choice1, choice2, choice3);
					place = 20;
				}
				
			} else if(place == 11) {
				if(!looted[3]) {
				JOptionPane.showMessageDialog(frame, "You steal a few paper clips. This is completely useless.\n"
						+ "You did not need to search the hospital's front desk.");
				player.addItem("paper clips");
				System.out.println(player.checkInventory());
				looted[3] = true;
				} else
					JOptionPane.showMessageDialog(frame, "You do not need anything else.");
			}
		}
		
		
		//button 2
		else if(e.getSource() == choice2) {
			
			if(place == 0) {
				JOptionPane.showMessageDialog(frame,"Dear Diary, \n"
					+ "Here goes another day of being grounded. \n"
					+ "I mean seriously, whatever happened in school \n"
					+ "does NOT have anything to do with home!! \n"
					+ "I swear by the day my parents just seem to get \n"
					+ "more annoying. Sigh, they even locked the front door \n"
					+ "with some weird keypad contraption like it's the future. \n"
					+ "Not like that won't stop me, I overheard them \n"
					+ "saying the keypad code the other day, " + num + ". \n"
					+ "Nice try mom and dad, but I think I'm gonna sneak out \n"
					+ "with my friends today.");
			
			} else if(place == 1) {
				Map.goNorth(textbox, choice1, choice2, choice3);
				place = 3;
			
			} else if(place == 2) {
				JOptionPane.showMessageDialog(frame, "ATTENTION! CAUTION! \n"
						+ "Due to the February 29th virus breakout in the village, this park will be in temporary lockdown. \n"
						+ "This will be enacted in April 19, 1936. DO NOT make contact with any individual \n"
						+ "or animal until the virus is resolved.");
			
			}else if(place == 3) {
				Map.goConstructionSite(textbox, choice1, choice2, choice3);
				place = 5;
			
			} else if(place == 4) {
				if(player.hasItem("crowbar")) {
					Map.goHospitalIn(textbox, choice1, choice2, choice3);
					place = 11;
				} else
					JOptionPane.showMessageDialog(frame, "You try to pull the planks off with your raw strength and willpower. \n"
							+ "The planks are not coming off...");
			
			} else if(place == 5) {
				JOptionPane.showMessageDialog(frame,"NOTICE: \n"
						+ "There seems to be a lack of resources at the cave. \n"
						+ "The cave you have issued near the park does NOT \n"
						+ "contain resources. The cave is also very steep, which \n"
						+ "provides a dangerous risk for our workers. \n"
						+ "Additionally, due to your inconsistent replies we must \n"
						+ "cancel our contract. Please let us know if you have any questions.\n");
			
			} else if(place == 6) {
				String input = JOptionPane.showInputDialog("There seems to be a microphonic device \n"
						+ "installed at the side of the \n"
						+ "The gate requires a verbal password.");
				
				if(password.equals(input)) {
					JOptionPane.showMessageDialog(frame, "You escape the village! \n"
							+ "But... what now?");
					Map.goEnding(textbox, choice1, choice2, choice3);
					place = 20;
				}
				
			} else if(place == 7) { 
				JOptionPane.showMessageDialog(frame, "Hey, \n"
						+ "I have installed the voice modeled you asked for \n"
						+ "at the main gate of Mattville. Sadly, I have not \n"
						+ "been able to install a voice recognition module \n"
						+ "along with the installment. If this is a concern \n"
						+ "for your village then please let me know. I am \n"
						+ "available from Monday to Thursday between 10 a.m. \n"
						+ "to 5 p.m. \n\n"
						+ "P.S. just incase if you forgot, the password for the \n"
						+ "gate is 'Ayushdagoat', whatever that means. :)");
			
			} else if(place == 9) {
				int choice = JOptionPane.showConfirmDialog(frame,"Are you sure?");
				if(choice == 0) {
					JOptionPane.showMessageDialog(frame, "You find yourself to walk seemlessly toward the light. \n"
							+ "However, the light does not seem to get larger. Infact, \n"
							+ "the light is losing its brightness the more you walk towards it. \n"
							+ "You try to head back but it's too late. You hear someone sprinting towards \n"
							+ "you. They tackle you to the ground and your head hits the rocks.");
					JOptionPane.showMessageDialog(frame,"You wake up from the fall and realize that you are being \n"
							+ "eaten by zombies. You try to push them back but there are too many of them. There \n"
							+ "is no point now. You slowly start to transform one by one. Congrats, you've become \n"
							+ "a zombie.");
					Map.goEnding(textbox, choice1, choice2, choice3);
					place = 20;
				}
				
			} else if(place == 11) {
				JOptionPane.showMessageDialog(frame,"You see a well organized and comfortable office. \n"
						+ "There is an open computer on the table. You try to \n"
						+ "turn it on, but there is no service in the village. \n"
						+ "You search the drawers and find a house key. \n"
						+ "You take it.");
				if(!looted[4]) {
					player.addItem("house key 1");
					looted[4] = true;
				}
			}
		}
		
		
		//button 3
		else if(e.getSource() == choice3) {
			
			if(place == 0) {
				String input;
				String numb = num +"";
				input = JOptionPane.showInputDialog("There's a locked keypad on the front door. \n"
						+ "Type the code:");
				
				if(numb.equals(input)) {
					Map.goMap(textbox,choice1,choice2,choice3);
					place++;
				}
			
			} else if(place == 1) {
				Map.goWest(textbox, choice1, choice2, choice3);
				place = 6;
				
			} else if(place == 2) {
					Map.goMap(textbox, choice1, choice2, choice3);
					place = 1;
				
			} else if(place == 4|| place == 5) {
				Map.goNorth(textbox, choice1, choice2, choice3);
				place = 3;
			
			} else if(place == 7) {
				if(ghoul) {
					JOptionPane.showMessageDialog(frame, "You leave the house. \n"
						+ "As you open the door, you hear someone's footsteps \n"
						+ "on the staircase. You turn around and a hungry ghoul \n"
						+ "comes running at you with a knife. You use your crowbar and \n"
						+ "manage to perfectly hit him on the head. As you question whether \n"
						+ "he is knocked out or dead, the ghoul slowly decays away. It may \n"
						+ "be best to leave him there.");
					ghoul = false;
					
				}
				Map.goWest(textbox, choice1, choice2, choice3);
				place = 6;
			
			} else if(place == 9) {
				JOptionPane.showMessageDialog(frame,"YOU CANNOT LEAVE");
				
			} else if(place == 11) {
				Map.goHospital(textbox, choice1, choice2, choice3);
				place = 4;
			
			} else {
				Map.goMap(textbox, choice1, choice2, choice3);
				place = 1;
			}
		}
		
		
		//inventory button
		else if(e.getSource() == inventory) {
			ArrayList<String> player_inventory = player.getInventory();
			String[] list = new String[player_inventory.size()];
			
			
			for(int i = 0; i < player_inventory.size(); i++) {
				list[i] = player_inventory.get(i);
			}
			for(int i = player_inventory.size(); i < list.length; i++) {
				list[i] = "";
			}
			
			if(list.length < 1) {
				JOptionPane.showMessageDialog(frame, "Your inventory is empty");
			} else
				used_item = JOptionPane.showOptionDialog(frame,"What do you want to use?", "Inventory", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, list, list[0]);
			
			if(used_item != -1 && list.length >= 1) {
				if(list[used_item] == "water") {
					int choice = JOptionPane.showConfirmDialog(frame,"Do you want to use " + list[used_item] + "?");
					if(choice == 0) {
						player.dropItem(list[used_item]);
						JOptionPane.showMessageDialog(frame, "You drink the water.");
					}
				} else if(list[used_item] == "medicine") {
					int choice = JOptionPane.showConfirmDialog(frame,"Do you want to use " + list[used_item] + "?");
					if(choice == 0) {
						player.dropItem(list[used_item]);
						JOptionPane.showMessageDialog(frame, "You use the medicine");
						player.setHealth(player.getHealth() + 20);
						health_label.setText("Health:" + player.getHealth());
					}
				} else if(list[used_item] == "crowbar") {
					JOptionPane.showMessageDialog(frame, "You need to use this on the hospital door.");
				} else if(list[used_item] == "paper clips") {
					JOptionPane.showMessageDialog(frame, "You got these from the hostpital's front desk. \n"
							+ "These might become useful...");
				} else if(list[used_item] == "house key 1") {
					JOptionPane.showMessageDialog(frame, "This key has a lot of keychains attached with it. \n"
							+ "Whoever owned it must have been a busy person.");
				}
			}
		}
	}
}
