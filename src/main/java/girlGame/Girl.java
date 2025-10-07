package girlGame;

import java.io.Serializable;
import java.util.ArrayList;

public class Girl implements Serializable{
	private String name;
	private ArrayList<String> talk;
	private ArrayList<String> image;
	private ArrayList<String> response1;
	private ArrayList<String> response2;
	
	
	
	public Girl() {}
	
	public Girl(String name, ArrayList<String> talk, ArrayList<String> image, ArrayList<String> response1, ArrayList<String> response2) {
		this.name = name;
		this.talk = talk;
		this.image = image;
		this.response1 = response1;
		this.response2 = response2;
		
	}
	
	public String getName() {return this.name;}

	public String getTalk(int a) {
		return talk.get(a);
	}
	
	public String getImage(int a) {
		return image.get(a);
	}

	public String getResponse1(int a) {
		return response1.get(a);
	}

	

	public String getResponse2(int a) {
		return response2.get(a);
	}

	
	
	
}