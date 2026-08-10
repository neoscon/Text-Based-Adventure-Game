import java.util.ArrayList;
/*
 double check east and north scenes
 start working on west (house 1, house 2, gate)
 maybe the paper clips can be used to open cave at the park? ;-;
 */
public class Player {	
	private int health;
	private ArrayList<String> inventory = new ArrayList<>(5);
	
	public Player() {health = 50;}
	
	public void setHealth(int h) {
		if(h < 100) health = h;
		else health = 100;
	}
	public void setInventory(ArrayList<String> i) {inventory = i;}
	
	public int getHealth() {return health;}
	public ArrayList<String> getInventory() {return inventory;}
	
	public void addItem(String item) {
		inventory.add(item);
	}
	
	public boolean dropItem(String item) {
		for(int i = 0; i < inventory.size(); i++) {
			if(inventory.get(i) == item) {
				inventory.remove(i);
				return true;
			}
		}
		return false;
	}
	
	public String checkInventory() {
		String list = "";
		for(int i = 0; i < inventory.size(); i++) {
			if(i == inventory.size()-1) {
				list += inventory.get(i) + ".";
			} else
			list += inventory.get(i) + ", ";
		}
		
		return list;
	}
	
	public boolean hasItem(String item) {
		for(int i = 0; i < inventory.size(); i++) {
			if(inventory.get(i) == item) {
				return true;
			}
		}
		return false;
	}
	
}