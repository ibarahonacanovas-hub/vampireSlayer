package org.ucm.tp1.exceptions;

public class GameException extends Exception // EXCEPCION DEL GAME
{
	
	private static final long serialVersionUID = 1L;
	private String texto;
	
	public GameException()
	{
		
	}
	
	public GameException(String word)
	{
		texto = word;
	}
	
	public GameException(String word, String problem)
	{
		texto = word + " " + problem;
	}
	
	public String showException()
	{
		return texto;
	}
}
