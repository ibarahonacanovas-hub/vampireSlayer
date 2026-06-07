package org.ucm.tp1.exceptions;

public class NotEnoughtCoinsException extends CommandExecuteException // EXCEPCION DE NO TENER MONEDAS SUFICIENTES
{

	private static final long serialVersionUID = 1L;

	public NotEnoughtCoinsException() { super(); }
	
	public NotEnoughtCoinsException(String word) { super(word); }
}
