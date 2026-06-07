package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;
public class AddBloodBankCommand extends Command {
	
	private int x;
	private int y;
	private int donecoins;
	
	public AddBloodBankCommand()
    {
        super("bank", "b", "[b]ank <x> <y> <z>", "add a blood bank with cost z in position x, y");
    }
	
    public Command parse(String[] commandWords)throws CommandParseException
    {
    	if( parseBankParamsCommand(commandWords) != null ) // GUARDAMOS LOS DATOS INTRODUCIDOS EN X E Y, INCLUIDO EL DATO DE LAS MONEDAS 
    	{
    		x=Integer.parseInt(commandWords[1]);
    		y=Integer.parseInt(commandWords[2]);
    		donecoins=Integer.parseInt(commandWords[3]);
    	}
    	return parseBankParamsCommand(commandWords);
    }	
	
    public boolean execute(Game game)throws CommandExecuteException
    {
    	return game.executeAddBloodBank(donecoins,x,y);// REALIZAMOS EL EXECUTE EN EL GAME PARA NO HACER UN COMANDO MUY EXTENSO 
    }

}
