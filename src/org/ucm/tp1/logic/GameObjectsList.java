package org.ucm.tp1.logic;
import java.util.ArrayList;
import org.ucm.tp1.logic.gameObjects.GameObject;

public class GameObjectsList {
	private ArrayList <GameObject> gameObject;
	
	public GameObjectsList()
	{
		gameObject=new ArrayList <GameObject>();
	}
	
	public void newElement(GameObject object) // AÑADIMOS ELEMENTO A LA LISTA
	{
		gameObject.add(object);	
	}
	
	public GameObject objectInsite(int x,int y) // TE DICE QUE HAY EN ESA CASILLA
	{
		
		for(GameObject object: gameObject)
		{
			if(object.occupiedPosition(x,y))
			{
				return object;
			}
		}
		return null;
	}
	
	public boolean occupiedPosition(int x,int y) // SI ESA POSICION ESTA OCUPADA 
	{
		return (objectInsite(x, y)!=null);
	}
	
	public String draw(int x,int y) // PASAMOS LO QUE HAY EN LA CASILLA A STRING PARA PINTAR
	{
		return this.objectInsite(x, y).toString();
	}
	
	public void walk() // HACEMOS QUE TODOS LOS ELEMENTOS DE LA LISTA SE MUEVAN
	{
		for(GameObject object: gameObject)
		{
			object.walk();
		}
	}
	
	public void attack() // DAMOS LA ORDEN DE ATACAR A TODOS LOS COMPONENTES DE LA LISTA
	{
		for(GameObject object: gameObject)
		{
			object.attack();
		}
	}
	
	public void clean() // SI EL ELEMENTO DE LA LISTA TIENE O DE VIDA SE LE LIMPIA
	{
		for(int i=0;i<gameObject.size();i++)
		{
			if(gameObject.get(i).gethealth()<=0)
			{
				gameObject.remove(i);
				i--;
			}
		}
	}
	
	public void garlicAttack(int valx)	// HACEMOS QUE LOS VAMPIROS RETROCEDAN
	{
		for(GameObject object: gameObject)
		{
			object.receiveGarlicAttack(valx);
			
		}
	}
	public void lightAttack()	// HACEMOS QUE LOS VAMPIROS MUERAN SI NO SON DRACULA
	{
		for(GameObject object: gameObject)
		{
			object.receiveLightAttack();
		}
	}
	
	
	public String boardToString()
	{
		 String board = "";

	        for(int i = 0; i < gameObject.size(); i++)
	        {
	            board += gameObject.get(i).serialize() + "\n";
	        }


	        return board;
	    }
	
}
