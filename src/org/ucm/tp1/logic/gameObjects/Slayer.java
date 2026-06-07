package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

public class Slayer extends GameObject {
	private static int coste=50; // LO QUE SE DEBE GASTAR PARA COMPRARLO 
	private static int danyo=1; // LO QUE QUITA POR GOLPE
	
	public Slayer(int x,int y,int health, Game game) 
	{
		super(x,y,health,game);
	}
	public String toString() // PARA MOSTRAR EN TABLERO COMO SE PIDE
	{
		
		return ("S ["+ this.health+"]");
			
	}
	public void attack()
	{
		if(health>0) // SI ESTA VIVO 
		{
			for(int i=x+1;i<game.valx();i++) // GOLPEA A LO QUE ESTA EN LA MISMA FILA 
			{
				IAttack other = game.objectInsite(i, y);
				if (other != null && other.receiveSlayerAttack(danyo)) 
				{ 	
					break; // PARA QUE GOLPEE DE UNO EN UNO
				}
			}
		}
	}
	
	public void walk() {} //NO SE MUEVEN
	
	public boolean receiveVampireAttack(int damage) // PARA EL DAÑO DEL VAMPIRO
	{
		health=health-damage;
		return false;
	}
	
	public static int costeSlayer()
	{
		return coste;
	}	

	public String serialize()
    {
        return("S;" + x + ";" + y + ";" + health);
    }
}



