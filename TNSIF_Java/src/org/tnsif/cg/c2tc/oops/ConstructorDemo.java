package org.tnsif.cg.c2tc.oops;

class PUBGPlayer{
	int playerID;
	String playerName;
	String playerType;
	int health;
	
	PUBGPlayer(){
		this.playerID=54;
		this.playerName="Guest";
		this.playerType="Soldier";
		this.health=85;
	}
	PUBGPlayer(int playerID, String playerName, String playerType, int health){
		this.playerID=playerID;
		this.playerName=playerName;
		this.playerType=playerType;
		this.health=health;
	}
	
	void displayPlayer() {
		System.out.println("Player ID: "+playerID);
		System.out.println("Player Name: "+playerName);
		System.out.println("playerType: "+playerType);
		System.out.println("health: "+ health);
		System.out.println("-------------");
	}
}

public class ConstructorDemo {
	
	public static void main(String[] args) {
		PUBGPlayer pg1=new PUBGPlayer();
		PUBGPlayer pg2=new PUBGPlayer(101,"Lakshmi", "Army", 45);
		pg1.displayPlayer();
		System.out.println("Resgistered Player");
		pg2.displayPlayer();

	}

}
