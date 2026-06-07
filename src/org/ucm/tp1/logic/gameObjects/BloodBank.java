package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

public class BloodBank extends GameObject {
	private int donecoins;
	public BloodBank(int x,int y,int donecoins, Game game) 
	{
		super(x,y,donecoins,game);
		this.donecoins=donecoins;
		health=1;
	}
	public String toString() // PARA MOSTRAR EN TABLERO COMO SE PIDE
	{
		
		return ("B ["+ donecoins+"]");
			
	}
	
	public void attack() {
		game.darMonedas(donecoins/10);
	}
	
	public void walk() {} // NO SE MUEVEN
	 
	public boolean receiveVampireAttack(int damage) // PARA EL DAÑO DEL VAMPIRO
	{if(health>0)
	{
		health=0;
	}
		return false;
	}
	
	public String serialize()
    {
        return("B;" + x + ";" + y + ";" + health+";" + donecoins);
    }
	
}
