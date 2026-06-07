package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;
public class AddVampireCommand extends Command {
	private int x;
	private int y;
	private String clase;
	
	public AddVampireCommand()
    {
        super("vampire", "v", "[v]ampire [<type>] <x> <y>. Type = {\"\"|\"D\"|\"E\"}", "add a vampire in position x, y");
    }
	
    public Command parse(String[] commandWords)throws CommandParseException
    {
    	if(commandWords.length==3) // SI INTRODUCIMOS 3 DATOS SERA UN VAMPIRO BASICO
    	{
    		if(	parseSiParamsCommand(commandWords) != null ) // GUARDAMOS LOS DATOS INTRODUCIDOS EN X E Y
    		{
    			try
    			{
    				
    				x=Integer.parseInt(commandWords[1]);
        			y=Integer.parseInt(commandWords[2]);
        			clase="v";
    			}
                catch (NumberFormatException nfeAdd)
                { 
                    throw new CommandParseException("[ERROR]: " + "Unvalid argument for add vampire command, number expected: "+"[v]ampire [<type>] <x> <y>. Type = {\"\"|\"D\"|\"E\"}"); 
                }
    			
    		}
    		return parseSiParamsCommand(commandWords);
    	}
    	else 
    	{
    		if(parseBankParamsCommand(commandWords)!=null)
    		{
    			try 
    			{
    				clase=(commandWords[1]);
				if(clase.equalsIgnoreCase("d")||clase.equalsIgnoreCase("e")||clase.equalsIgnoreCase("v"))
				{
					x=Integer.parseInt(commandWords[2]);
    				y=Integer.parseInt(commandWords[3]);
    			
				}
				else
                {
                    throw new CommandParseException("[ERROR]: Unvalid type: [v]ampire [<type>] <x> <y>. Type = {\"\"|\"D\"|\"E\"}");
                }

    			} 
            catch (NumberFormatException nfeAdd)
    			{ 
                throw new CommandParseException("[ERROR]: " + "Unvalid argument for add vampire command, number expected: "+"[v]ampire [<type>] <x> <y>. Type = {\"\"|\"D\"|\"E\"}"); 
            	}
    		}
    		return parseBankParamsCommand(commandWords);
    	}
    	
    }

    public boolean execute(Game game)throws CommandExecuteException
    {
     	return game.executeAddVampire(x, y, clase); // REALIZAMOS EL EXECUTE EN EL GAME PARA NO HACER UN COMANDO MUY EXTENSO 
    }
    

}

