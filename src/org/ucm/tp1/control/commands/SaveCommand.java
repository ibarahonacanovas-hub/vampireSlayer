package org.ucm.tp1.control.commands;
import java.io.FileWriter;
import java.io.IOException;

import org.ucm.tp1.BuffyVampireSlayer;
import org.ucm.tp1.exceptions.CommandExecuteException;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.logic.Game;

public class SaveCommand extends Command
{	
	private String name;
	
	public SaveCommand()
	{
		super("Save", "s", "[S]ave <filename>", "Save the state of the game to a file.");
	}
	
	public Command parse(String[] commandWords) throws CommandParseException
	{
		Command aux = parse2ParamsCommand(commandWords);
		if(aux != null)
		{
			name = commandWords[1];
		}
		return aux;
	}

	@Override
	public boolean execute(Game game) throws CommandExecuteException {
		try(FileWriter myWriter = new FileWriter(name + ".dat");)
		{
			myWriter.write(game.serializeCommand());
				
			myWriter.write(BuffyVampireSlayer.welcomeMsg + "\n");
				
			System.out.println("Game successfully saved to file " + name + ".dat.");
				
		}
			catch (IOException e) { e.printStackTrace(); }
			return false;
		
	}
}
