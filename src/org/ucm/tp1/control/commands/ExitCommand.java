package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;
	public class ExitCommand  extends Command
{
    public ExitCommand ()
    {
        super("exit", "e", "[e]xit", "exit game");
    }
    
    public Command parse(String[] commandWords)throws CommandParseException
    {
        return parseNoParamsCommand(commandWords);
    }

    public boolean execute(Game game)throws CommandExecuteException
    {
        game.exit(); // LLAMAMOS A LA FUNCION EXIT DEL GAME 
        return false; // PARA QUE NO PINTE EL TABLERO AL LLEGAR AL CONTROLLER
    }


}