package org.ucm.tp1.exceptions;

public class UnvalidPositionException extends CommandExecuteException //EXCEPCION DE POSICION DE ELEMENTO NO CORRECTA
{
	
	private static final long serialVersionUID = 1L;

	public UnvalidPositionException() { super(); }
	
	public UnvalidPositionException(String word) { super(word); }
}
