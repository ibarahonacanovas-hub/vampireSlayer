package org.ucm.tp1.control.commands;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandExecuteException;

public class SerializeCommand extends Command
{	
	public SerializeCommand()
	{
		super("serialize", "z", "Seriali[z]e", "Serializes the board.");
	}
	
	public boolean execute(Game game)throws CommandExecuteException
	{
		System.out.println(game.serializeCommand() + "\n");
		
		return false;
	}
	
	public Command parse(String[] commandWords)throws CommandParseException
	{
		return parseNoParamsCommand(commandWords);
	}
}
