package org.ucm.tp1.logic.gameObjects;

import org.ucm.tp1.logic.Game;

public  class ExplosiveVampire extends NormalVampire{       
	int danyo=1; 
	int rangoExpl=3;
	public ExplosiveVampire(int x,int y,int health, Game game) 
	{
		super(x,y,health,game);
	}
	public String toString()
	{
		return ("EV ["+this.health+"]"); 
	}
	public boolean receiveSlayerAttack(int damage)
	{
		super.receiveSlayerAttack(damage);
			if(health<=0)
			{
			
				for(int i=0;i<rangoExpl;i++)	// EXPLOTA Y HACE DAÑO A LOS VAMPIROS DE SU ALREDEDOR
				{
					for(int j=0;j<rangoExpl;j++)
					{
						IAttack other = game.objectInsite(x+i-1, y+j-1);
			            if (other != null )
			            {
			            	other.receiveExplosiveVampireAttack(danyo);
			            }
					}
				}
			}
			return true;
	}
	public void receiveLightAttack()
	{
		super.receiveLightAttack();
			for(int i=0;i<rangoExpl;i++)		// EXPLOTA Y HACE DAÑO A LOS VAMPIROS DE SU ALREDEDOR
			{
				for(int j=0;i<rangoExpl;j++)
				{
					IAttack other = game.objectInsite(x+i-1, y+j-1);
		            if (other != null )
		            {
		            	other.receiveExplosiveVampireAttack(danyo);
		            }
				}
			}
			game.clean();
	}
	

	public String serialize()
    {
        return("EV;" + x + ";" + y + ";" + health+";"+ciclitos());
    }
	
}