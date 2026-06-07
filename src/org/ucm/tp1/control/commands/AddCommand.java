package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandExecuteException;
import org.ucm.tp1.exceptions.CommandParseException;
	public class AddCommand extends Command
	{
	private int x;
	
	private int y;
	
    public AddCommand()
    {
        super("add", "a", "[a]dd <x> <y>", "add a slayer in position x, y");
    }
    
    public Command parse(String[] commandWords)throws CommandParseException
    {
    	if( parseSiParamsCommand(commandWords) != null ) // GUARDAMOS LOS DATOS INTRODUCIDOS EN X E Y
    	{
    		try {
    		x=Integer.parseInt(commandWords[1]);
    		y=Integer.parseInt(commandWords[2]);
    		}
    		catch(NumberFormatException nfeAdd)
            { 
                throw new CommandParseException("[ERROR]: " + "Unvalid argument for add slayer command, number expected: "+"[a]dd <x> <y>");
            }
    	}
    	return parseSiParamsCommand(commandWords);
    }

    public boolean execute(Game game)throws CommandExecuteException
    {
        // ERROR capture excepciones
    		try {
    			return game.executeAdd(x, y); 
    			}
    			catch(CommandExecuteException e)
    			{
    				throw new CommandExecuteException(e.showException());
    			}// REALIZAMOS EL EXECUTE EN EL GAME PARA NO HACER UN COMANDO MUY EXTENSO 
	
    }
}

	
  
