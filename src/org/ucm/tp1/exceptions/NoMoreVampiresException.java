package org.ucm.tp1.exceptions;

public class NoMoreVampiresException extends CommandExecuteException // EXCEPCION DE NUMERO DE VAMPIROS IGUAL A 0
{
	
	private static final long serialVersionUID = 1L;

	public NoMoreVampiresException() { super(); }
	
	public NoMoreVampiresException(String word) { super(word); }
}
