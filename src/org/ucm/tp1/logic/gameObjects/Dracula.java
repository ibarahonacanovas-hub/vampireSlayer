package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

public class Dracula extends NormalVampire{       
	int danyo=5; 	// DAÑO EN 5 PARA QUE MATE DE UN TOQUE
	public static boolean DraculaAlive;
	public Dracula(int x,int y,int health, Game game) 
	{
		super(x,y,health,game);
		DraculaAlive=true;
	}
	public String toString()
	{
		return ("D ["+this.health+"]"); // PARA REPRESENTAR LOS VAMPIROS COMO SE SOLICITA
	}
	public void attack()
	{
		if(health>0)
		{
			IAttack other = game.objectInsite(x - 1, y);
			
            if (other != null )
            {
            	other.receiveVampireAttack(danyo);
            }
		}
		
		
	}
	
	public static boolean getDraculalive()
	{
		return DraculaAlive;
	}
	public static boolean setDraculalive()
	{
		return DraculaAlive=false;
	}

	public boolean receiveSlayerAttack(int damage)
	{
		super.receiveSlayerAttack(damage);
		if(health<=0)
		{
			DraculaAlive=false;
		}
		return true;
	}
	public void receiveLightAttack() {
		health=health-0;
	};
	
	public String serialize()
    {
        return("D;" + x + ";" + y + ";" + health+";"+ciclitos());
    }

	public void receiveGarlicAttack(int valx)
	{
		super.receiveGarlicAttack(valx);
		if(health<=0)
		{
			DraculaAlive=false;
		}

	}
	
}

