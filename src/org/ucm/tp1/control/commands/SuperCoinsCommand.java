package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;

public class SuperCoinsCommand extends Command{
	
	public SuperCoinsCommand()
    {
        super("coins", "c", "[c]oins", "add 1000 coins");
    }

    public Command parse(String[] commandWords)throws CommandParseException
    {
        return parseNoParamsCommand(commandWords);
    }
	
    public boolean execute(Game game)throws CommandExecuteException
    {
        game.superCoins(); // LLAMAMOS A LA FUNCION SUPERCOINS EN EL GAME  
        return true; // PARA QUE NOS PINTE EL TABLERO Y LOS DATOS PERTINENTES DESDE EL CONTROLLER
    }
}
