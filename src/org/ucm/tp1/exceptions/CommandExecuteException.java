package org.ucm.tp1.exceptions;

public class CommandExecuteException extends GameException // EXCEPCION DE EJECUCION
{

	private static final long serialVersionUID = 1L;

	public CommandExecuteException() { super(); }
	
	public CommandExecuteException(String word) { super(word); }
}
