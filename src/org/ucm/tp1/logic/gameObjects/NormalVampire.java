package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

public abstract class NormalVampire extends GameObject{      
	
	// CLASE QUE ALBERGA AL RESTO DE VAMPIROS
	
	int danyo=1;
	private static boolean llegado = false;
	private int ciclos=1; 	// PARA QUE SE MUEVAN CADA DOS CICLOS
	protected static int numerovampiros;
	protected static int vampirosentablero;
	
	public NormalVampire(int x,int y,int health, Game game) 
	{
		super(x,y,health,game);
		numerovampiros--;
		vampirosentablero++;
	}
	
	public void walk() 		// MUEVE AL VAMPIRO
	{
		if(ciclos<=0)
		{
			if(x==0)
			{
				x--;
				llegado=true; 
			}
				else if(game.cabe(x-1,y)&&(game.existeCasilla(x-1,y)))
				{
					ciclos=1;
					x--;
					
				}
				else
				{
					ciclos--;
				}
		}
		else
		{
			ciclos--;
		}
	}
	public int ciclitos()
	{
		return ciclos;
	}
	

	public static boolean hanllegado()
	{
		return llegado;
	}

	public void receiveLightAttack()
	{
		health=0;
		vampirosentablero--;
			
	}

	public boolean receiveSlayerAttack(int damage)
	{
		if(health>0)
		{
			health=health-damage;
			if(health<=0)
			{
				vampirosentablero--;
			}
			
		}
		return true;
	}

	public void receiveGarlicAttack(int valx)
	{
		ciclos=1;
		if(valx-1==x)
		{
			health=0;
			vampirosentablero--;
		
		}
		else if((game.cabe(x+1,y)&&(game.existeCasilla(x+1,y))))
		{
			x++;
		}
	}
	public boolean receiveExplosiveVampireAttack(int damage)
	{
		if(health>0)
		{
			health-=damage;
			if(health<=0)
			{
				vampirosentablero--;
			}
			
		}
		return false;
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
	
	public static int getnumerovampiros()
    {
        return numerovampiros;
    }

    public static int getvampirosentablero()
    {

        return vampirosentablero;
    }

    public static void init(int num)
    {
        numerovampiros = num;
        vampirosentablero = 0;
        llegado=false;
       
    }
    
}

