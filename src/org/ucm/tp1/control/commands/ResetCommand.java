package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;
public class ResetCommand extends Command
{
    public ResetCommand()
    {
        super("reset", "r", "[r]eset", "reset game");
    }

    public Command parse(String[] commandWords)throws CommandParseException
    {
        return parseNoParamsCommand(commandWords);
    }
    
    public boolean execute(Game game)throws CommandExecuteException
    {
        game.reiniciar(); // LLAMAMOS A LA FUNCION REINICIAR EN EL GAME  
        return true; // PARA QUE NOS PINTE EL TABLERO Y LOS DATOS PERTINENTES DESDE EL CONTROLLER
    }
}