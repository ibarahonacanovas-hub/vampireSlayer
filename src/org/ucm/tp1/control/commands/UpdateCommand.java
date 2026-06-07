package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;
public class UpdateCommand extends Command
{
    public UpdateCommand()
    {
        super("", "n", "[n]one | []", "update");
    }
    
    public Command parse(String[] commandWords)throws CommandParseException
    {
        return parseNoParamsCommand(commandWords);
    }

    public boolean execute(Game game)throws CommandExecuteException
    {
    	game.update(); // LLAMAMOS A LA FUNCION UPDATE EN EL GAME 
        return true; // PARA PINTAR EL TABLERO,DATOS AL VOLVER AL CONTROLLER
    }
}