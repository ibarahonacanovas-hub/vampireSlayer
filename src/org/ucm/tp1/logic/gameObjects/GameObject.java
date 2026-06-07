package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

public abstract class GameObject implements IAttack{
	protected int health;
	protected int x,y;
	protected String symbol;
	protected Game game;
	public GameObject(int x, int y, int health, Game game)
    {
        this.game = game;
        this.y = y;
        this.x = x;
        this.health = health;
    
    }
	//ATACAR MOVERSE VER SI POSICION SERIALIZE TO STRING 
	
	  public int gethealth() 
	    {
	        return health;   
	    }
	  
	   public abstract String toString();
    
    public int x()           
    {
        return x;
    }

    public int y()            
    {
        return y;
    }
       
    public boolean occupiedPosition(int x, int y) // LA POSICION QUE OCUPA
    {
        if( this.x == x && this.y == y)
        {
            return true;
        }
        	return false;
    }
 
    public abstract void walk();
	public abstract String serialize();

}
