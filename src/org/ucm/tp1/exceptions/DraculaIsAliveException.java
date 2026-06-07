package org.ucm.tp1.exceptions;

public class DraculaIsAliveException extends CommandExecuteException // EXCEPCION DE QUE HAY UN DRACULA VIVO EN LA PARTIDA
{
	
	private static final long serialVersionUID = 1L;

	public DraculaIsAliveException() { super(); }
	
	public DraculaIsAliveException(String word) { super(word); }
}
