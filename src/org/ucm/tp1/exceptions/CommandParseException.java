package org.ucm.tp1.exceptions;

public class CommandParseException extends GameException // EXCEPCION DE ERROR EN EL COMANDO QUE INTRODUCIMOS
{
	private static final long serialVersionUID = 1L;

	public CommandParseException(String word) { super(word); }
	
	public CommandParseException() { super(); }
}
