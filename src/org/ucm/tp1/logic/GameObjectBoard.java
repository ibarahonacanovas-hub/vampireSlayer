package org.ucm.tp1.logic;

import java.util.Random;
import org.ucm.tp1.logic.gameObjects.GameObject;


public class GameObjectBoard 
{ 
	private GameObjectsList list;

	// FUNCIONES QUE LLAMAN A OTRAS YA EN LA LISTA 
	 public GameObjectBoard(Game game, Random rand) 
	 {
	    list= new GameObjectsList(); 
	 }
	 
	 public void addGeneral(GameObject gameObject)
	{
		 list.newElement(gameObject);
	}
	 
	 public void attack() 
	 {
		 list.attack();
	 }
		
	 public void clean()
	 {
		list.clean();
	 }
	 
	 public boolean thereisObject(int x,int y)
	 {
		 return list.occupiedPosition(x,y);
	 }
	
	 public String siteToString(int x,int y)
	 {
		return list.draw(x,y);
	 }
	
	 public void walk()
	 {
		list.walk();
	 }
	
	 public GameObject objectInsite(int x, int y) 
	 {
        return list.objectInsite(x, y);
	 }
	 
	 public void garlicAttack(int valx)
	 {
		list.garlicAttack(valx);
	 }
	 
	 public void lightAttack()
	 {
		list.lightAttack();
	 }
		
	public String boardToString()
	{
		return list.boardToString();
	}
}
