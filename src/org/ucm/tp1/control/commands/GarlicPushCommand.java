package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;

import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;

public class GarlicPushCommand extends Command {
	public GarlicPushCommand()
    {
        super("garlic", "g", "[g]arlic ", "pushes back vampires");
    }

    public Command parse(String[] commandWords)throws CommandParseException
    {
        return parseNoParamsCommand(commandWords);
    }
	
    public boolean execute(Game game)throws CommandExecuteException
    {
    return game.executeGarlicPush(); // REALIZAMOS EL EXECUTE EN EL GAME PARA EVITAR UN COMMAND EXTENSO
    }
}
