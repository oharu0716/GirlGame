package girlGame;
import java.io.Serializable;

public class Player implements Serializable{
	private String name;
	private int step;
	private int choice;
	
	public Player() {}
	
	public Player(String name) {
		this.name = name;
		this.step = 0;
	}
	
	public String getName() {return this.name;}
	
	public int getStep() {return this.step;}
	
	public void setStep(int a) {this.step = a;}

	public int getChoice() {
		return this.choice;
	}

	public void setChoice(int choice) {
		this.choice = choice;
	}
	
	
}
