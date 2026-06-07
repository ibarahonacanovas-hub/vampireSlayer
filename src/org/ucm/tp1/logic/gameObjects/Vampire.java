package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

	public class Vampire extends NormalVampire{      // VAMPIRO NORMAL QUE SOLAMENTE ATACA Y SE MUEVE 
	int danyo=1;
	
	public Vampire(int x,int y,int health, Game game) 
	{
		super(x,y,health,game);
	}
	public String toString()
	{
		return ("V ["+this.health+"]"); // PARA REPRESENTAR LOS VAMPIROS COMO SE SOLICITA
	}
	
	public String serialize()
    {
        return("V;" + x + ";" + y + ";" + health+";"+ciclitos());
    }

}
